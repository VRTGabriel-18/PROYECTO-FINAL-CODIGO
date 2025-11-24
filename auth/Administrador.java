package auth;

import model.Usuario;

public class Administrador extends Usuario {
    private static final String USUARIO = "admin";
    private static final String CONTRASENA = "1234";

    public Administrador() {
        super(USUARIO);
    }

    @Override
    public boolean autenticar(String credencial) {
        return CONTRASENA.equals(credencial);
    }

    @Override
    public void mostrarMenu() {
        // Implementación delegada al MenuAdministrador
    }
}