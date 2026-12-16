package cl.duoc.huellitas.model;

import java.security.PublicKey;

public enum EstadoEstadia {

    RESERVADA(1,"Reservada"),
    HOSPEDADA(2,"Hospedada"),
    LISTA_PARA_RETIRO(3, "Lista para retiro"),
    RETIRADA(4,"Retirada");

    private final int id;
    private final String nombre;

    EstadoEstadia(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public boolean esFinal() { return this == RETIRADA;  }

    public  EstadoEstadia siguiente(){
        if (esFinal()){
            throw new IllegalStateException("La mascota ya fue retirada; no hay un estado siguiente.");
        }
        return  values()[ordinal() +1];
    }

    public static EstadoEstadia desdeId(int id){
        for (EstadoEstadia e : values()){
            if (e.id == id) return e;
        }
        throw new IllegalArgumentException("Estado Desconocido: " + id);
    }
}
