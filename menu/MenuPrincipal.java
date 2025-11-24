package menu;

import auth.Autenticador;
import auth.Administrador;
import auth.Cliente;
import model.Usuario;
import util.Validador;
import java.util.Scanner;

public class MenuPrincipal {
    private Scanner scanner;
    private MenuAdministrador menuAdmin;
    private MenuCliente menuCliente;

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.menuAdmin = new MenuAdministrador();
        this.menuCliente = new MenuCliente();
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("¡BIENVENIDO AL MENU PRINCIPAL DE IAN.CELL TU ALIADO DE CONFIANZA!");
            System.out.println("PARA CONTINUAR DEBES ELEGIR UNA DE LAS SIGUIENTES OPCIONES.");
            System.out.println("\nOPCIONES DE INGRESO");
            System.out.println("1. SOY ADMINISTRADOR");
            System.out.println("2. SOY CLIENTE");
            System.out.println("3. SALIR");

            String opcion = Validador.leerString("\nSelecciona según corresponda: ");

            switch (opcion) {
                case "1":
                    System.out.println("\n------ BIENVENIDO AL MENU DE ADMINISTRADOR ------");
                    Usuario admin = new Administrador();
                    if (Autenticador.autenticarUsuario(admin, scanner)) {
                        menuAdmin.mostrarMenu();
                    }
                    break;
                    
                case "2":
                    System.out.println("\n------ BIENVENIDO AL MENU DEL CLIENTE ------");
                    Usuario cliente = new Cliente();
                    if (Autenticador.autenticarUsuario(cliente, scanner)) {
                        menuCliente.mostrarMenu();
                    }
                    break;
                    
                case "3":
                    System.out.println("\n¡Gracias por visitar IAN.CELL. ¡Hasta pronto!");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("\n------ Opción inválida, intenta nuevamente. ------");
            }
        }
    }
}