package Views;

import Models.Producto;

import java.util.List;

// Vista de consola: solo se encarga de mostrar datos
public class ProductoView {

    public void mostrarLista(List<? extends Producto> productos) {
        System.out.println("\nLISTA DE PRODUCTOS");
        if (productos.isEmpty()) {
            System.out.println("  (No hay productos registrados)");
        } else {
            for (Producto p : productos) {
                System.out.println("  " + p);
            }
        }
        System.out.println();
    }

    public void mostrarProducto(Producto producto) {
        if (producto != null) {
            System.out.println("\n>> Producto encontrado: " + producto);
        } else {
            System.out.println("\n>> Producto NO encontrado.");
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("Info: " + mensaje);
    }
}

