package model;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<Producto> items;
    private double total;

    public Carrito() {
        this.items = new ArrayList<>();
        this.total = 0.0;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        // Verificar stock disponible
        Inventario inventario = Inventario.getInstancia();
        Producto productoInventario = inventario.buscarProducto(producto.getId());
        
        if (productoInventario != null && productoInventario.getCantidad() >= cantidad) {
            Producto itemCarrito = producto.copiar();
            itemCarrito.setCantidad(cantidad);
            items.add(itemCarrito);
            calcularTotal();
            System.out.printf("%d unidades de '%s' añadidas al carrito.\n", cantidad, producto.getNombre());
        } else {
            System.out.println("Stock insuficiente o producto no disponible.");
        }
    }

    public boolean eliminarProducto(String id) {
        boolean eliminado = items.removeIf(p -> p.getId().equals(id));
        if (eliminado) {
            calcularTotal();
        }
        return eliminado;
    }

    public void vaciarCarrito() {
        items.clear();
        total = 0.0;
    }

    private void calcularTotal() {
        total = items.stream()
                .mapToDouble(p -> p.getPrecio() * p.getCantidad())
                .sum();
    }

    public List<Producto> getItems() {
        return new ArrayList<>(items);
    }

    public double getTotal() {
        return total;
    }

    public void mostrarCarrito() {
        System.out.println("\n------ TU CARRITO DE COMPRAS ------");
        if (items.isEmpty()) {
            System.out.println("El carrito está vacío.");
        } else {
            items.forEach(System.out::println);
            System.out.printf("TOTAL: $%,.0f\n", total);
        }
    }

    public boolean procesarCompra() {
        Inventario inventario = Inventario.getInstancia();
        
        // Verificar stock antes de procesar
        for (Producto item : items) {
            Producto productoInventario = inventario.buscarProducto(item.getId());
            if (productoInventario == null || productoInventario.getCantidad() < item.getCantidad()) {
                System.out.printf("Stock insuficiente para: %s\n", item.getNombre());
                return false;
            }
        }
        
        // Actualizar stock
        for (Producto item : items) {
            inventario.actualizarStock(item.getId(), item.getCantidad());
        }
        
        vaciarCarrito();
        return true;
    }
}