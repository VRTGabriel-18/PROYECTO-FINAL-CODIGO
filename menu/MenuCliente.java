package menu;

import model.Inventario;
import model.Carrito;
import model.Producto;
import util.Validador;

public class MenuCliente {
    private Inventario inventario;
    private Carrito carrito;

    public MenuCliente() {
        this.inventario = Inventario.getInstancia();
        this.carrito = new Carrito();
    }

    public void mostrarMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("* MENU DEL CLIENTE *");
            System.out.println("1. Ver catálogo de productos");
            System.out.println("2. Añadir productos al carrito");
            System.out.println("3. Eliminar productos del carrito");
            System.out.println("4. Ver carrito actual");
            System.out.println("5. Finalizar compra");
            System.out.println("6. Volver al menu principal");

            String opcion = Validador.leerString("\nElige la opción que necesites: ");

            switch (opcion) {
                case "1":
                    verCatalogo();
                    break;
                case "2":
                    añadirAlCarrito();
                    break;
                case "3":
                    eliminarDelCarrito();
                    break;
                case "4":
                    verCarrito();
                    break;
                case "5":
                    finalizarCompra();
                    break;
                case "6":
                    System.out.println("\n------ Gracias por visitar IAN.CELL. ¡Hasta pronto! ------");
                    return;
                default:
                    System.out.println("\n------ Opción inválida, intenta nuevamente. ------");
            }
        }
    }

    private void verCatalogo() {
        inventario.mostrarInventario();
    }

    private void añadirAlCarrito() {
        System.out.println("\n------ AÑADIR PRODUCTOS AL CARRITO ------");
        inventario.mostrarInventario();
        
        String id = Validador.leerString("\nIngrese el ID del producto que desea añadir: ");
        Producto producto = inventario.buscarProducto(id);
        
        if (producto != null) {
            int cantidad = Validador.leerEntero("Ingrese la cantidad: ");
            carrito.agregarProducto(producto, cantidad);
        } else {
            System.out.println("\n------ PRODUCTO NO ENCONTRADO ------");
        }
    }

    private void eliminarDelCarrito() {
        System.out.println("\n------ ELIMINAR PRODUCTOS DEL CARRITO ------");
        carrito.mostrarCarrito();
        
        String id = Validador.leerString("\nIngrese el ID del producto que desea eliminar: ");
        
        if (carrito.eliminarProducto(id)) {
            System.out.println("\n------ PRODUCTO ELIMINADO DEL CARRITO ------");
        } else {
            System.out.println("\n------ ID NO ENCONTRADO EN EL CARRITO ------");
        }
    }

    private void verCarrito() {
        carrito.mostrarCarrito();
    }

    private void finalizarCompra() {
        if (carrito.getItems().isEmpty()) {
            System.out.println("\n------ TU CARRITO ESTÁ VACÍO ------");
            return;
        }

        carrito.mostrarCarrito();
        System.out.printf("\nTOTAL A PAGAR: $%,.0f\n", carrito.getTotal());
        
        if (Validador.leerSiNo("¿Confirmar compra? (sí/no): ")) {
            if (carrito.procesarCompra()) {
                System.out.println("\n------ COMPRA REALIZADA CORRECTAMENTE ------");
                System.out.println("¡Gracias por tu compra en IAN.CELL!");
            } else {
                System.out.println("\n------ ERROR AL PROCESAR LA COMPRA ------");
                System.out.println("Verifica el stock de los productos.");
            }
        }
    }
}