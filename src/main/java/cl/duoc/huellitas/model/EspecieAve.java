package cl.duoc.huellitas.model;

public enum EspecieAve {
    CANARIO("Canario"),

    PERIQUITO("Periquito"),

    CATA("Cata"),

    LORO("Loro");

    private final String nombre;

    EspecieAve(String nombre) {this.nombre = nombre;}

    public String getNombre() {return nombre;}

    @Override
    public String toString(){return nombre;}

}