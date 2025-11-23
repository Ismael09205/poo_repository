public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock,
                               String fechaVencimiento, boolean requiereRefrigeracion) {
        super(codigo, nombre, precioBase, stock);
        if (fechaVencimiento == null || fechaVencimiento.trim().isEmpty())
            throw new IllegalArgumentException("Fecha de vencimiento no puede ser vacía");
        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) {
        if (fechaVencimiento == null || fechaVencimiento.trim().isEmpty())
            throw new IllegalArgumentException("Fecha de vencimiento no puede ser vacía");
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean isRequiereRefrigeracion() { return requiereRefrigeracion; }
    public void setRequiereRefrigeracion(boolean requiereRefrigeracion) {
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase();
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | ALIMENTO Vence: %s | Refrig: %b",
                fechaVencimiento, requiereRefrigeracion);
    }
}

