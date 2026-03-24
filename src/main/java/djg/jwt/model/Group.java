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
@Table(name = "Grupos")
public class Group {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGrupo;
    private String nombre;
    
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<Permission> permisos;
}
