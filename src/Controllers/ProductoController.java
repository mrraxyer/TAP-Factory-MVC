package Controllers;

import Models.Producto;

import java.util.ArrayList;
import java.util.List;

// T debe ser Producto o subclase de Producto
public class ProductoController<T extends Producto> {

    private List<T> lista = new ArrayList<>();

    // Agregar producto a la lista
    public void agregar(T producto) {
        lista.add(producto);
    }

    // Obtener todos los productos
    public List<T> obtenerTodos() {
        return lista;
    }

    // Buscar producto por ID
    public T buscarPorId(int id) {
        for (T p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Eliminar producto por ID
    public boolean eliminar(int id) {
        return lista.removeIf(p -> p.getId() == id);
    }
}

