package escuela.codigo.escuelacodigo.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import escuela.codigo.escuelacodigo.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
