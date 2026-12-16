package cl.duoc.huellitas.model;

public enum Tamanno {


    PEQUENNO("Pequeño"),

    MEDIANO("Mediano"),

    GRANDE("Grande");

    private final String nombre;

    Tamanno(String nombre) {this.nombre = nombre;}

    public String getNombre() {return nombre;}

    @Override
    public String toString() {return nombre;}

}