package escuela.codigo.escuelacodigo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import escuela.codigo.escuelacodigo.dto.ProductoDto;
import escuela.codigo.escuelacodigo.service.ProductoService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@AllArgsConstructor
@RestController
@RequestMapping("/api/producto")
public class ProductoController {

    private ProductoService productoService;

    @PostMapping("save")
    public ResponseEntity<ProductoDto> createProdcuto(@RequestBody ProductoDto productoDto){
        ProductoDto savedProducto  = productoService.crearProducto(productoDto);
        return new ResponseEntity<>(savedProducto, HttpStatus.CREATED);
    }
}
