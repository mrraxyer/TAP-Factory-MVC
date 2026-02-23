package Models;

public class Ropa extends Producto {

    private String talla;

    public Ropa(int id, String nombre, double precio, String talla) {
        super(id, nombre, precio);
        this.talla = talla;
    }

    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }

    @Override
    public String getTipo() { return "Ropa"; }

    @Override
    public String toString() {
        return super.toString() + " | Talla: " + talla;
    }
}

