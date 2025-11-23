import java.util.ArrayList;
import java.util.Collections;
public class Concesionaria {
    private ArrayList<Vehiculo>inventario=new ArrayList<>();

    public void agregarVehiculo(Vehiculo v){
        if(v==null){
            throw new NullPointerException("Vehiculo no puede ser null");
        }
        inventario.add(v);
    }
    public double calcularTotalImpuestos(){

        if(inventario.isEmpty()){
            throw new IllegalStateException("No hay vehiculos en el inventario");
        }
        double total=0;
        for (Vehiculo v:inventario){
            total+=v.calcularImpuestoCirculacion();
        }
        return total;
    }
    public Vehiculo obtenerVehiculoMasCaro(){
        if(inventario.isEmpty()){
            throw new IllegalStateException("No hay vehiculos en el inventario");
        }
        Vehiculo mayor=inventario.get(0);
        for(Vehiculo v:inventario){
            if(v.getPrecio()> mayor.getPrecio()){
                mayor=v;
            }
        }
        return mayor;
    }
    public void ordenarPorPrecio(){
        Collections.sort(inventario);
    }
    public void mostrarInventario(){
        for(Vehiculo v:inventario){
            System.out.println(v);
        }
    }

}
