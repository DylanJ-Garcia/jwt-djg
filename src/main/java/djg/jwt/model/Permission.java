package djg.jwt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Permisos")
public class Permission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPermiso;
    private String descripcion;
    private String permiso; // Ej: "VT_FC_CR"
}
