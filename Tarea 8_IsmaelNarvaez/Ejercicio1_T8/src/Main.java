//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
            Vehiculo v1 = new Auto("Chevrolet", "Sail", 1800, 15000.00);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

//Probar exepcion negativa
        try {
            Vehiculo v2 = new Auto("Toyota", "Sorento", 2000, -15);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        }


        //Agregar 6 vehiculos
        //Autos
        Vehiculo a1 = new Auto("Peugot", "CT-H1", 2014, 20000.00, 4);
        Vehiculo a2 = new Auto("Mazda", "BT-50", 2012, 13000.00, 5);
        //Moto
        Vehiculo m1 = new Moto("Yamaha", "XTZ-125", 2024, 4000.00, 250);
        Vehiculo m2 = new Moto("Sukida", "Tk-Cr300", 2019, 2686.00, 350);
        //Camion
        Vehiculo c1 = new Camion("Hino", "H-32", 2018, 48000.00, 40);
        Vehiculo c2 = new Camion("Chevrolet", "CH-48", 2021, 68000.00, 70);
        //Agregar al array List
        Concesionaria c=new Concesionaria();
        c.agregarVehiculo(a1);
        c.agregarVehiculo(a2);
        c.agregarVehiculo(m1);
        c.agregarVehiculo(m2);
        c.agregarVehiculo(c1);
        c.agregarVehiculo(c2);
        //Si se comenta todos los objetos ingresados al arraylist el try catch funciona
        //Probar calcularTotalImpuestos
        try{
            c.calcularTotalImpuestos();
        }catch(IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println("El total de impuestos es: "+c.calcularTotalImpuestos());
        System.out.println(c.obtenerVehiculoMasCaro());
        c.ordenarPorPrecio();
        //Lista ordendada por precio
        System.out.println("/".repeat(10)+"Lista ordenada por precio"+ "/".repeat(10));
        c.mostrarInventario();
    }
}