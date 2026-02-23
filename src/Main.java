import Controllers.ProductoController;
import Models.Producto;
import Utils.ProductoFactory;
import Views.ProductoView;

public class Main {

    public static void main(String[] args) {

        // Instancias de MVC
        ProductoController<Producto> controller = new ProductoController<>();
        ProductoView view = new ProductoView();

        // Crear productos usando la Factory
        Producto p1 = ProductoFactory.crearProducto("electronico", 1, "Laptop HP",   1500.00, "HP");
        Producto p2 = ProductoFactory.crearProducto("electronico", 2, "iPhone 15",    999.99, "Apple");
        Producto p3 = ProductoFactory.crearProducto("ropa",        3, "Polo Adidas",   49.90, "M");
        Producto p4 = ProductoFactory.crearProducto("ropa",        4, "Jeans Levis",   89.90, "L");

        // Agregar al controller
        controller.agregar(p1);
        controller.agregar(p2);
        controller.agregar(p3);
        controller.agregar(p4);

        // Mostrar todos
        view.mostrarLista(controller.obtenerTodos());

        // Buscar por ID
        view.mostrarMensaje("Buscando producto con ID 2...");
        view.mostrarProducto(controller.buscarPorId(2));

        // Eliminar
        boolean eliminado = controller.eliminar(3);
        view.mostrarMensaje("Eliminar producto ID 3: " + (eliminado ? "Eliminado" : "No encontrado"));

        // Lista final
        view.mostrarLista(controller.obtenerTodos());
    }
}

