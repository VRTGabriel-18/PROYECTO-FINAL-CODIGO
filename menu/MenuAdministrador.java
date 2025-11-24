package menu;

import model.Inventario;
import model.Producto;
import util.Validador;

public class MenuAdministrador {
    private Inventario inventario;

    public MenuAdministrador() {
        this.inventario = Inventario.getInstancia();
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("* MENU DEL ADMINISTRADOR *");
            System.out.println("1. Añadir productos al inventario");
            System.out.println("2. Ver inventario de productos");
            System.out.println("3. Eliminar productos del inventario");
            System.out.println("4. Volver al menú principal");

            String opcion = Validador.leerString("\nElige la opción que necesites: ");

            switch (opcion) {
                case "1":
                    añadirProducto();
                    break;
                case "2":
                    verInventario();
                    break;
                case "3":
                    eliminarProducto();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("\n------ Opción inválida, intenta nuevamente. ------");
            }
        }
    }

    private void añadirProducto() {
        System.out.println("\n------ AÑADIR PRODUCTOS AL INVENTARIO ------");
        
        String id = Validador.leerString("Ingrese el ID del producto: ");
        String nombre = Validador.leerString("Ingrese el nombre del producto: ");
        double precio = Validador.leerDouble("Ingrese el precio del producto: $");
        int cantidad = Validador.leerEntero("Ingrese la cantidad del producto: ");

        Producto producto = new Producto(id, nombre, precio, cantidad);
        inventario.agregarProducto(producto);
        
        System.out.println("\n------ PRODUCTO AGREGADO CORRECTAMENTE ------");
    }

    private void verInventario() {
        inventario.mostrarInventario();
    }

    private void eliminarProducto() {
        System.out.println("\n------ ELIMINAR PRODUCTOS DEL INVENTARIO ------");
        inventario.mostrarInventario();
        
        String id = Validador.leerString("\nIngrese el ID del producto que desea eliminar: ");
        
        if (inventario.eliminarProducto(id)) {
            System.out.println("\n------ PRODUCTO ELIMINADO CORRECTAMENTE ------");
        } else {
            System.out.println("\n------ ID NO ENCONTRADO ------");
        }
    }
}