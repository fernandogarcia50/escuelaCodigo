package escuela.codigo.escuelacodigo.service.impl;

import org.springframework.stereotype.Service;

import escuela.codigo.escuelacodigo.dto.ProductoDto;
import escuela.codigo.escuelacodigo.entity.Producto;
import escuela.codigo.escuelacodigo.mapper.ProductoMapper;
import escuela.codigo.escuelacodigo.repository.ProductoRepository;
import escuela.codigo.escuelacodigo.service.ProductoService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoServiceImpl implements ProductoService{

    private ProductoRepository productoRepository;

    @Override
    public ProductoDto crearProducto(ProductoDto productoDto) {

        Producto producto = ProductoMapper.mapToProducto(productoDto);
        Producto productoSave = productoRepository.save(producto);

        return ProductoMapper.mapToProdcutoDto(productoSave);
    }

}
