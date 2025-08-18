package com.alura.literatura.principal;

import com.alura.literatura.service.LibroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private final LibroService libroService;

    public Principal(LibroService libroService) {
        this.libroService = libroService;
    }

    public void mostrarMenu(){
        int caso = -1;
        do {

            System.out.print("""
                    **********MENU**********
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado anho
                    5 - Listar por idiomas
                    0 - Salir
                    ************************
                    """);
            try {
                caso = Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){}

            switch (caso){
                case 1:
                    libroService.buscarLibroPorTitulo();
                    break;
                case 2:
                    libroService.obtenerLibros();
                    break;
                case 3:
                    libroService.obtenerAutores();
                    break;
                case 4:
                    libroService.obtenerAutoresVivos();
                    break;
                case 5:
                    libroService.buscarLibrosPorIdioma();
                default:
                    System.out.println("Ingrese una opcion valida.");
                    break;
                case 0:
                    System.out.println("Cerrando el programa...");
                    break;
            }
        }while (caso != 0);
    }
}
