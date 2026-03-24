package djg.jwt.model;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Roles")
public class Role {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRol;
    private String nombre; // Ej: "ROL_VENDEDOR"
    
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<Group> grupos;
}
