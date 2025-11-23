public class ProductoElectronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock,
                               String marca, int garantiaMeses) {
        super(codigo, nombre, precioBase, stock);
        if (marca == null || marca.trim().isEmpty())
            throw new IllegalArgumentException("Marca no puede ser vacía");
        if (garantiaMeses <= 0)
            throw new IllegalArgumentException("Garantía debe ser mayor a 0");
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty())
            throw new IllegalArgumentException("Marca no puede ser vacía");
        this.marca = marca;
    }

    public int getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses <= 0) throw new IllegalArgumentException("Garantía debe ser > 0");
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12;
    }

    public boolean aplicarGarantia() {
        return garantiaMeses == 12;
    }

    public double aplicarGarantia(int mesesExtras) {
        if (mesesExtras <= 0) throw new IllegalArgumentException("mesesExtras > 0");
        // costo adicional simple por mes extra
        return mesesExtras * 1.0;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | ELECTRÓNICO Marca: %s | Garantía: %d meses",
                marca, garantiaMeses);
    }
}
