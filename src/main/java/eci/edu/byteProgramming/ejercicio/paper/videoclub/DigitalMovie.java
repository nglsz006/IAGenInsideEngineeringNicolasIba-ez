package eci.edu.byteProgramming.ejercicio.paper.videoclub;

public class DigitalMovie extends Movie {

    public DigitalMovie(String title, double price, boolean available) {
        super(title, price, available);
    }

    @Override
    public MovieType getType() {
        return MovieType.DIGITAL;
    }
}
