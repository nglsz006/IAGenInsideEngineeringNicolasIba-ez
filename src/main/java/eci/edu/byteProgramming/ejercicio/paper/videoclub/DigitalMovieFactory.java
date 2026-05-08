package eci.edu.byteProgramming.ejercicio.paper.videoclub;

public class DigitalMovieFactory implements MovieFactory {

    @Override
    public Movie createMovie(String title, double price, boolean available) {
        return new DigitalMovie(title, price, available);
    }
}
