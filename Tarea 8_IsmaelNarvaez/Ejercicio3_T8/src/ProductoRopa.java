public class ProductoRopa extends Producto {
    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precioBase, int stock,
                        String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        if (talla == null || talla.trim().isEmpty())
            throw new IllegalArgumentException("Talla no puede ser vacía");
        if (material == null || material.trim().isEmpty())
            throw new IllegalArgumentException("Material no puede ser vacío");
        this.talla = talla;
        this.material = material;
    }

    public String getTalla() { return talla; }
    public void setTalla(String talla) {
        if (talla == null || talla.trim().isEmpty()) throw new IllegalArgumentException("Talla no puede ser vacía");
        this.talla = talla;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String material) {
        if (material == null || material.trim().isEmpty()) throw new IllegalArgumentException("Material no puede ser vacío");
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | ROPA Talla: %s | Material: %s", talla, material);
    }
}


