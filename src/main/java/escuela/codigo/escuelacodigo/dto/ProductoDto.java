package escuela.codigo.escuelacodigo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDto {

    private Long id;
    private double precio;
    private String categoria;
    private int stock;

}
