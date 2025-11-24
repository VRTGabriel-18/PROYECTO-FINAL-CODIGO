package auth;

import model.Usuario;

public class Cliente extends Usuario {
    private static final String CEDULA_VALIDA = "123456789";

    public Cliente() {
        super(CEDULA_VALIDA);
    }

    @Override
    public boolean autenticar(String credencial) {
        return CEDULA_VALIDA.equals(credencial);
    }

    @Override
    public void mostrarMenu() {
        // Implementación delegada al MenuCliente
    }
}