package cl.digitalfix.catalog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tecnicos_catalogo")
@Getter
@NoArgsConstructor
public class Tecnico {
    @Id
    @Column(length = 100)
    private String id;
    @Column(nullable = false, length = 150)
    private String nombre;
    @Column(nullable = false, length = 254)
    private String email;
    @Column(nullable = false)
    private boolean activo;

    public Tecnico(String id, String nombre, String email, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.activo = activo;
    }
}
