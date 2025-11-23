public abstract class Producto {
    private String codigo;
    private String nombre;
    private double precioBase;
    private int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        if (codigo == null || codigo.trim().isEmpty())
            throw new IllegalArgumentException("Código no puede ser vacío");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre no puede ser vacío");
        if (precioBase <= 0)
            throw new PrecioInvalidoException("Precio debe ser mayor a 0");
        if (stock < 0)
            throw new IllegalArgumentException("Stock no puede ser negativo");
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty())
            throw new IllegalArgumentException("Código no puede ser vacío");
        this.codigo = codigo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("Nombre no puede ser vacío");
        this.nombre = nombre;
    }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) throw new PrecioInvalidoException("Precio debe ser mayor a 0");
        this.precioBase = precioBase;
    }

    public int getStock() { return stock; }
    public void setStock(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    @Override
    public String toString() {
        return String.format("%s - %s | PrecioBase: %.2f | Stock: %d",
                codigo, nombre, precioBase, stock);
    }
}
