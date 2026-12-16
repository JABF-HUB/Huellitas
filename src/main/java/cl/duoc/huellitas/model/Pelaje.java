package cl.duoc.huellitas.model;

public enum Pelaje {
    CORTO("Corto"),
    LARGO("Largo");

    private final String nombre;

    Pelaje(String nombre) {this.nombre = nombre;}

    public String getnombre() {return nombre;}

    @Override
    public String toString() {return nombre;}

}

