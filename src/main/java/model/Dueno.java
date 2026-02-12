package model;

public class Dueno extends Usuario {

    public Dueno() {
        super.setRol("Dueno");
    }

    public Dueno(int id, String nombre) {
        super(id, nombre, "Dueno");
    }
}
