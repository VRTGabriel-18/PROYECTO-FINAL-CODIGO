package model;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private static Inventario instancia;
    private List<Producto> productos;

    // Constructor privado para Singleton
    private Inventario() {
        this.productos = new ArrayList<>();
        inicializarDatosPredefinidos();
    }

    // Método estático para obtener la instancia única
    public static Inventario getInstancia() {
        if (instancia == null) {
            instancia = new Inventario();
        }
        return instancia;
    }

    // Datos predefinidos (Hardcoded)
    private void inicializarDatosPredefinidos() {
        productos.add(new Producto("001", "Nevera Mabbe 15 kilos", 1200000, 5));
        productos.add(new Producto("002", "Lavadora Mabbe 7 kilos", 1020000, 3));
        productos.add(new Producto("003", "Televisor LG 55'", 2500000, 8));
        productos.add(new Producto("004", "Smartphone Samsung Galaxy", 1800000, 12));
    }

    // Métodos de gestión
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public boolean eliminarProducto(String id) {
        return productos.removeIf(p -> p.getId().equals(id));
    }

    public Producto buscarProducto(String id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public boolean actualizarStock(String id, int cantidad) {
        Producto producto = buscarProducto(id);
        if (producto != null && producto.getCantidad() >= cantidad) {
            producto.setCantidad(producto.getCantidad() - cantidad);
            return true;
        }
        return false;
    }

    public void mostrarInventario() {
        System.out.println("\n------ INVENTARIO DE PRODUCTOS DISPONIBLES ------");
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            productos.forEach(System.out::println);
        }
    }
}