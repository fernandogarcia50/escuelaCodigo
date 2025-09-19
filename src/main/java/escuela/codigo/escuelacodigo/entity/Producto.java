package escuela.codigo.escuelacodigo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter // con estas anotaciones se crean los getters de cada uno de los atributos de la clase
@Setter // con estas anotaciones se crean los setters de cada uno de los atributos de la clase
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "precio", nullable = false)
    private double precio;

    @Column(name = "categoria", nullable = false)
    private String categoria;

    @Column(name = "stock", nullable = false)
    private int stock;

}
