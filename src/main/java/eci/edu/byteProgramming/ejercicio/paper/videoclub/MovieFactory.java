package eci.edu.byteProgramming.ejercicio.paper.videoclub;

public interface MovieFactory {
    Movie createMovie(String title, double price, boolean available);
}
