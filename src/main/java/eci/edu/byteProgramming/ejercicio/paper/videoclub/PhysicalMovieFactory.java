package eci.edu.byteProgramming.ejercicio.paper.videoclub;

public class PhysicalMovieFactory implements MovieFactory {

    @Override
    public Movie createMovie(String title, double price, boolean available) {
        return new PhysicalMovie(title, price, available);
    }
}
