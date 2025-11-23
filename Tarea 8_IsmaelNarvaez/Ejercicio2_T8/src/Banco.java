import java.util.ArrayList;
import java.util.Random;

public class Banco {
    public ArrayList<CuentaBancaria> cuentas=new ArrayList<>();
    public String nombre;

    public Banco(String nombre) {
        if(nombre.isEmpty() || nombre==null){
            throw new IllegalArgumentException("El nombre no puede estar vacio o ser nulo");
        }
        this.nombre = nombre;
    }

    public static String generarNumeroCuenta(){
        Random ran=new Random();
        StringBuilder nc=new StringBuilder();
        for(int i=0;i<10;i++){
            nc.append(ran.nextInt(10));
        }
        return nc.toString();
    }
    public void abrirCuenta(CuentaBancaria cuenta){
        if(cuenta==null){
            throw new NullPointerException("Cuenta no pude ser null");
        }
        cuentas.add(cuenta);
    }
    public void transferir(String origen, String destino, double monto) throws SaldoInsuficienteException {

        if (monto <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor a 0.");
        }

        // Buscar cuentas
        CuentaBancaria cuentaOrigen = null;
        CuentaBancaria cuentaDestino = null;

        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(origen)) {
                cuentaOrigen = c;
            }
            if (c.getNumeroCuenta().equals(destino)) {
                cuentaDestino = c;
            }
        }

        // Validar existencia
        if (cuentaOrigen == null || cuentaDestino == null) {
            throw new IllegalArgumentException("Alguna de las cuentas no existe.");
        }

        // Retirar de origen
        cuentaOrigen.retirar(monto);

        // Depositar en destino
        cuentaDestino.depositar(monto);

        System.out.println("Transferencia realizada con exito.");
    }
    public void aplicarInteresesAhorros() {
        for (CuentaBancaria c : cuentas) {
            if (c instanceof CuentaAhorros) {
                CuentaAhorros ca = (CuentaAhorros) c;
                if (ca.getSaldo() == 0) {
                    throw new CuentaInactivaException("La cuenta de ahorros está inactiva: " + ca.getTitular());
                }
                ca.aplicarInteres();
            }
        }
    }
    public double obtenerSaldoTotal() {
        if (cuentas.isEmpty()) {
            throw new IllegalStateException("No hay cuentas en el banco.");
        }
        double total = 0;
        for (CuentaBancaria c : cuentas) {
            total += c.getSaldo();
        }
        return total;
    }
    public void ordenarPorSaldo() {
        int n = cuentas.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (cuentas.get(j).getSaldo() > cuentas.get(j + 1).getSaldo()) {
                    CuentaBancaria temp = cuentas.get(j);
                    cuentas.set(j, cuentas.get(j + 1));
                    cuentas.set(j + 1, temp);
                }
            }
        }
    }
    public void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas para mostrar.");
            return;
        }
        for (CuentaBancaria c : cuentas) {
            System.out.println(c);
        }
    }

}

