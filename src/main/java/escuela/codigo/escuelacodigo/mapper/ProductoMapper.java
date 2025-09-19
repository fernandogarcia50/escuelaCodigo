package escuela.codigo.escuelacodigo.mapper;

import escuela.codigo.escuelacodigo.dto.ProductoDto;
import escuela.codigo.escuelacodigo.entity.Producto;

public class ProductoMapper {

    public static ProductoDto mapToProdcutoDto(Producto producto){
        return new ProductoDto(
            producto.getId(),
            producto.getPrecio(),
            producto.getCategoria(),
            producto.getStock()
        );
    }

    public static Producto mapToProducto(ProductoDto productoDto){
        return new Producto(
            productoDto.getId(),
            productoDto.getPrecio(),
            productoDto.getCategoria(),
            productoDto.getStock()
        );
    }
}
