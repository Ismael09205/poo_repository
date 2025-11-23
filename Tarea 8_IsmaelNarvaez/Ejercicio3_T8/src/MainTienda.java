public class MainTienda {
    public static void main(String[] args) {
        Inventario inv = new Inventario("MiTienda");

        // probar crear producto con precio negativo
        try {
            new ProductoRopa(Inventario.generarCodigo("ROPA"), "PrendaX", -10.0, 5, "M", "Algodon");
        } catch (RuntimeException e) {
            System.out.println("Error al crear producto: " + e.getMessage());
        }

        // probar crear producto con código vacío
        try {
            new ProductoAlimenticio("", "Leche", 1.5, 10, "2025-12-01", true);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Agregar 10 productos válidos
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Electro1", 120.0, 5, "MarcaA", 12));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Electro2", 220.0, 3, "MarcaB", 24));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Leche", 1.5, 10, "2025-12-01", true));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Pan", 0.8, 4, "2025-06-01", false));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Camiseta", 25.0, 6, "L", "Algodón"));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Pantalon", 40.0, 2, "M", "Mezcla"));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Auriculares", 45.0, 8, "MarcaC", 12));
        inv.agregarProducto(new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Queso", 5.0, 1, "2025-03-01", true));
        inv.agregarProducto(new ProductoRopa(Inventario.generarCodigo("ROPA"), "Chaqueta", 80.0, 3, "XL", "Cuero"));
        inv.agregarProducto(new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Cargador", 15.0, 12, "MarcaD", 6));

        System.out.println(inv);

        // venta exitosa
        try {
            Producto p = inv.getProductos().get(0);
            double total = inv.venderProducto(p.getCodigo(), 2);
            System.out.println("Venta exitosa. Total: " + total);
        } catch (Exception e) {
            System.out.println("Error en venta: " + e.getMessage());
        }

        // venta con cantidad negativa
        try {
            inv.venderProducto(inv.getProductos().get(1).getCodigo(), -1);
        } catch (Exception e) {
            System.out.println("Venta inválida: " + e.getMessage());
        }

        // venta con stock insuficiente
        try {
            Producto p = inv.getProductos().get(2);
            inv.venderProducto(p.getCodigo(), 1000);
        } catch (StockInsuficienteException e) {
            System.out.println("Stock insuficiente: " + e.getMessage());
        }

        // buscar producto inexistente
        try {
            inv.buscarPorCodigo("NOEXISTE-0000");
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Busqueda: " + e.getMessage());
        }

        // calcular valor inventario
        try {
            double valor = inv.calcularValorInventario();
            System.out.println("Valor inventario: " + valor);
        } catch (Exception e) {
            System.out.println("Error al calcular valor: " + e.getMessage());
        }

        // listar productos con stock < 5
        System.out.println("Productos con stock < 5:");
        for (Producto prod : inv.listarProductosBajoStock(5)) {
            System.out.println(prod);
        }

        // ordenar por precio y mostrar
        inv.ordenarPorPrecio();
        System.out.println("Después de ordenar por precio:");
        System.out.println(inv);
    }
}
