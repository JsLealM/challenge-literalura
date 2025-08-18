package com.alura.literatura.repository;

import com.alura.literatura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface LibroRepository extends JpaRepository<Libro, Long> {

    @Query("SELECT l.titulo FROM Libro l WHERE l.autor.id = :id")
    List<String> buscarTituloLibrosPorIdAutor(Long id);

    @Query("SELECT l FROM Libro l WHERE l.idioma = :idioma")
    List<Libro> buscarLibrosPorIdioma (String idioma);
}
