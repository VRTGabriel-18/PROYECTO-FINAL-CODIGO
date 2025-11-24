package model;

public abstract class Usuario {
    protected String identificacion;
    
    public Usuario(String identificacion) {
        this.identificacion = identificacion;
    }
    
    public abstract boolean autenticar(String credencial);
    public abstract void mostrarMenu();
}