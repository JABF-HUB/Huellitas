package cl.duoc.huellitas.model;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public class Tutor implements Serializable{
    @Serial
    private static final long serialVersionUID = 1L;

    private int id;
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String email;
}
