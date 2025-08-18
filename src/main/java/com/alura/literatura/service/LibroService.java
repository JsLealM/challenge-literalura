package com.alura.literatura.service;


import com.alura.literatura.model.*;
import com.alura.literatura.repository.AutorRepository;
import com.alura.literatura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private Scanner scanner = new Scanner(System.in);
    private final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    private void save (Libro libro, Autor autor, Long idAutor){
        if (libroRepository.findById(libro.getId()).isEmpty()){
            if (idAutor == -1){
                autorRepository.save(autor);
                libroRepository.save(libro);
                System.out.println("Libro guardado exitosamente.");
            }else {
                Optional<Autor> autorOptional = autorRepository.findById(idAutor);
                if (autorOptional.isPresent()){
                    libro.setAutor(autorOptional.get());
                    libroRepository.save(libro);
                    System.out.println("Libro guardado exitosamente.");
                }
            }
        }else {
            System.out.println("No se puede registrar el libro mas de una vez.");
        }
    }

    public void buscarLibroPorTitulo (){
        System.out.print("Escribe el libro que quieres buscar: ");
        var texto = scanner.nextLine();
        DatosLibro datosBuscados = getDatosLibros(texto);
        if (datosBuscados == null){
            System.out.println("Libro no encontrado");
        }else {
            Autor autor = new Autor(datosBuscados.autor().getFirst());
            Libro libro = new Libro(datosBuscados, autor);
            Optional<Long> idAutor = autorRepository.buscarIdPorNombreAutor(autor.getNombre());
            if (idAutor.isPresent()){
                save(libro, autor, idAutor.get());
            }else {
                save(libro, autor, (long) -1);
            }

        }
    }

    private DatosLibro getDatosLibros(String texto) {
        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + texto.toLowerCase().replace(" ","%20"));
        Datos datos = conversor.obtenerDatos(json, Datos.class);
        Optional<DatosLibro> datosBuscados = datos.Libros().stream().filter(l -> l.titulo().toLowerCase().contains(texto.toLowerCase())).findFirst();
        if (datosBuscados.isPresent()){
            DatosLibro datosLibro = datosBuscados.get();
            return datosLibro;
        }else {
            return null;
        }
    }

    public void obtenerLibros (){
        libroRepository.findAll().forEach(System.out::println);
    }

    public void obtenerAutores() {
        autorRepository.findAll().stream().forEach(autor -> {
            List<String> titulos = libroRepository.buscarTituloLibrosPorIdAutor(autor.getId());
            System.out.print(autor);
            System.out.print("Libros: " + titulos + '\n');
            System.out.println();
                }
        );
    }

    public void obtenerAutoresVivos() {
        System.out.print("Ingrese el anho vivo de autor(es) que deseas buscar: ");
        var anho = Integer.parseInt(scanner.nextLine());
        autorRepository.buscarAutoresVivos(anho).stream().forEach(autor -> {
            List<String> titulos = libroRepository.buscarTituloLibrosPorIdAutor(autor.getId());
            System.out.print(autor);
            System.out.print("Libros: " + titulos + '\n');
            System.out.println();
        });
    }

    public void buscarLibrosPorIdioma() {
        List<Libro> libros = new ArrayList<>();
        while (true){
            System.out.print("""
                Ingrese el idioma para buscar los libros:
                es -> espanol
                en -> ingles
                fr -> frances
                pt -> portugues
                Salir...
                """);
            String idioma = scanner.nextLine();
            libros = libroRepository.buscarLibrosPorIdioma(idioma.toLowerCase().trim());
            if (idioma.equalsIgnoreCase("salir")){
                System.out.println("Saliendo del menu de idiomas...");
                break;
            } else if (libros.isEmpty()) {
                System.out.println("No hay libros con ese idioma. Intente de nuevo.");
            }else{
                break;
            }
        }
        libros.forEach(System.out::println);
    }
}
