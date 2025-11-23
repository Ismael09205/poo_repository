import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.trim().isEmpty())
            throw new IllegalArgumentException("Nombre tienda no puede ser vacío");
        this.nombreTienda = nombreTienda;
        this.productos = new ArrayList<>();
    }

    public String getNombreTienda() { return nombreTienda; }
    public void setNombreTienda(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.trim().isEmpty())
            throw new IllegalArgumentException("Nombre tienda no puede ser vacío");
        this.nombreTienda = nombreTienda;
    }

    // devolver copia inmutable simple de la lista para evitar exponer la lista interna
    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public static String generarCodigo(String categoria) {
        int n = 1000 + (int)(Math.random() * 9000);
        return categoria.toUpperCase() + "-" + n;
    }

    public void agregarProducto(Producto p) {
        if (p == null) throw new NullPointerException("Producto no puede ser null");
        productos.add(p);
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) return p;
        }
        throw new ProductoNoEncontradoException("Producto con código " + codigo + " no encontrado");
    }

    public double venderProducto(String codigo, int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser > 0");
        Producto p = buscarPorCodigo(codigo);
        if (p.getStock() < cantidad) throw new StockInsuficienteException("Stock insuficiente: " + p.getStock());
        p.setStock(p.getStock() - cantidad);
        return p.calcularPrecioFinal() * cantidad;
    }

    public double calcularValorInventario() {
        if (productos.isEmpty()) throw new IllegalStateException("Inventario vacío");
        double total = 0.0;
        for (Producto p : productos) {
            total += p.calcularPrecioFinal() * p.getStock();
        }
        return total;
    }

    public List<Producto> listarProductosBajoStock(int minimo) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() < minimo) resultado.add(p);
        }
        return resultado;
    }

    // bubble sort por precio final ascendente
    public void ordenarPorPrecio() {
        int n = productos.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (productos.get(j).calcularPrecioFinal() > productos.get(j + 1).calcularPrecioFinal()) {
                    Producto tmp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, tmp);
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tienda: ").append(nombreTienda).append("\n");
        for (Producto p : productos) sb.append(p).append("\n");
        return sb.toString();
    }
}
