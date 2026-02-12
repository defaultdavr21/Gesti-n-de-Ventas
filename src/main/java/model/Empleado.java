package model;

public class Empleado extends Usuario {

    public Empleado() {
        // Su rol será siempre "Empleado"
        super.setRol("Empleado");
    }

    public Empleado(int id, String nombre) {
        super(id, nombre, "Empleado");
    }
}
