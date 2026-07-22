package com.gustavo.inventario.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gustavo.inventario.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNombreIgnoreCase(String nombre);

    @Query("select distinct c from Categoria c left join fetch c.productos order by c.nombre asc")
    List<Categoria> findAllWithProductos();
}
