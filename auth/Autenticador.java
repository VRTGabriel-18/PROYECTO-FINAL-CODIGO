package auth;

import model.Usuario;
import java.util.Scanner;

public class Autenticador {
    // Factory Method para crear usuarios
    public static Usuario crearUsuario(String tipo) {
        switch (tipo.toLowerCase()) {
            case "administrador":
                return new Administrador();
            case "cliente":
                return new Cliente();
            default:
                throw new IllegalArgumentException("Tipo de usuario no válido");
        }
    }

    public static boolean autenticarUsuario(Usuario usuario, Scanner scanner) {
        int intentos = 3;
        
        while (intentos > 0) {
            String credencial;
            
            if (usuario instanceof Administrador) {
                System.out.print("Contraseña: ");
            } else {
                System.out.print("Número de cédula: ");
            }
            
            credencial = scanner.nextLine();
            
            if (usuario.autenticar(credencial)) {
                System.out.println("\n------ INFORMACIÓN CORRECTA ------");
                return true;
            } else {
                intentos--;
                System.out.printf("\n------ Credencial incorrecta, te quedan %d intentos. ------\n", intentos);
            }
        }
        
        System.out.println("\n------ Cumpliste con los intentos establecidos ------");
        return false;
    }
}