package Models;

public class Electronico extends Producto {

    private String marca;

    public Electronico(int id, String nombre, double precio, String marca) {
        super(id, nombre, precio);
        this.marca = marca;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    @Override
    public String getTipo() { return "Electrónico"; }

    @Override
    public String toString() {
        return super.toString() + " | Marca: " + marca;
    }
}

