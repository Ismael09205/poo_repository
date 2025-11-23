public abstract class Vehiculo implements Comparable<Vehiculo>{
    private String marca;
    private String modelo;
    private int anio;
    private double precio;


    public double getPrecio() {
        return precio;
    }


    public Vehiculo(String marca, String modelo, int anio, double precio) {
        if(marca==null || marca.isEmpty()){
            throw new IllegalArgumentException("La marca no puede ser nula o vacia");
        }

        if (anio<1900 || anio>2025){
            throw new IllegalArgumentException("Año fuera del rango establecido");
        }
        if(precio<=0){
            throw new IllegalArgumentException("El precio no pude ser 0 ni negativo");
        }
        if(modelo==null || marca.isEmpty()){
            throw new IllegalArgumentException("El modelo no pude ser nulo ni estar vacio");
        }
        this.marca=marca;
        this.modelo=modelo;
        this.anio=anio;
        this.precio=precio;

    }
    public abstract double calcularImpuestoCirculacion();

    @Override
    public String toString() {
        return "Vehiculo" +
                "\nMarca: " + marca  +
                "\nModelo: " + modelo  +
                "\nAño: " + anio +
                "\nPrecio: " + precio;

    }

    @Override
    public int compareTo(Vehiculo v) {
        return Double.compare(this.precio,v.precio);
    }
}
