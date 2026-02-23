package Utils;

import Models.Electronico;
import Models.Producto;
import Models.Ropa;

// Factory: decide qué tipo de Producto crear
public class ProductoFactory {

    public static Producto crearProducto(String tipo, int id, String nombre, double precio, String extra) {
        switch (tipo.toLowerCase()) {
            case "electronico":
                return new Electronico(id, nombre, precio, extra); // extra = marca
            case "ropa":
                return new Ropa(id, nombre, precio, extra);        // extra = talla
            default:
                throw new IllegalArgumentException("Tipo de producto desconocido: " + tipo);
        }
    }
}

