package djg.jwt.security;



import djg.jwt.model.User;
import djg.jwt.model.Permission;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtEncoder jwtEncoder;

    public String generateToken(User usuario) {
        Instant now = Instant.now();

        // 1. Aplanamos la jerarquía: Usuario -> Roles -> Grupos -> Permisos
        // Usamos la potencia de los Streams de Java 21
        String scope = usuario.getRoles().stream()
                .flatMap(rol -> rol.getGrupos().stream())
                .flatMap(grupo -> grupo.getPermisos().stream())
                .map(Permission::getPermiso) // Extrae "VT_FC_CR", etc.
                .distinct()
                .collect(Collectors.joining(" "));

        // 2. Definimos los Claims (El contenido del JSON del Token)
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plus(1, ChronoUnit.DAYS)) // Expira en 24h
                .subject(usuario.getUsername())
                .claim("idUsuario", usuario.getIdUsuario())
                .claim("nivel", usuario.getNivel()) // Tu campo nivel del JSON
                .claim("scope", scope)             // Los permisos para @PreAuthorize
                .build();

        // 3. Firmamos el token con el algoritmo HS256
        var encoderParameters = JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), 
                claims
        );

        return this.jwtEncoder.encode(encoderParameters).getTokenValue();
    }
}