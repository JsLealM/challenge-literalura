package com.alura.literatura.repository;

import com.alura.literatura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface AutorRepository extends JpaRepository<Autor, Long> {

    @Query("SELECT a.id FROM Autor a WHERE a.nombre LIKE %:nombreAutor%")
    Optional<Long> buscarIdPorNombreAutor(String nombreAutor);


    @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento <= :anho AND a.fechaFallecimiento > :anho")
    List<Autor> buscarAutoresVivos(Integer anho);
}
