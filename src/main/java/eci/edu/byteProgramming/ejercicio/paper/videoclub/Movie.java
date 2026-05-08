package eci.edu.byteProgramming.ejercicio.paper.videoclub;

public abstract class Movie {
    protected String title;
    protected double price;
    protected boolean available;
    protected MovieType type;

    public Movie(String title, double price, boolean available) {
        this.title = title;
        this.price = price;
        this.available = available;
    }

    public abstract MovieType getType();

    public String getDisplayType() {
        return getType() == MovieType.PHYSICAL ? "[Fisica]" : "[Digital]";
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    @Override
    public String toString() {
        return getDisplayType() + " " + title + " - $" + price;
    }
}
