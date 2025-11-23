public class Main {
    public static void main(String[] args) {

        // 1) Probar crear cuenta con titular vacío
        try {
            CuentaBancaria prueba1 = new CuentaBancaria(Banco.generarNumeroCuenta(), "", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Prueba titular vacío: " + e.getMessage());
        }

        // 2) Probar crear cuenta con saldo negativo
        try {
            CuentaBancaria prueba2 = new CuentaBancaria(Banco.generarNumeroCuenta(), "Juan", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Prueba saldo negativo: " + e.getMessage());
        }

        // 3) Crear banco y 6 cuentas válidas (2 de cada tipo)
        Banco banco = new Banco("BancoEjemplo");

        // CuentasAhorros
        CuentaAhorros ca1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Ana", 1000.0, 0.03);
        CuentaAhorros ca2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Luis", 0.0, 0.02); // saldo 0 para probar CuentaInactivaException

        // CuentasCorriente
        CuentaCorriente cc1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "María", 500.0, 300.0);
        CuentaCorriente cc2 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Pedro", 1200.0, 0.0);

        // CuentasInversion
        CuentaInversion ci1 = new CuentaInversion(Banco.generarNumeroCuenta(), "Empresa A", 10000.0, 500.0, 0.12);
        CuentaInversion ci2 = new CuentaInversion(Banco.generarNumeroCuenta(), "Empresa B", 2000.0, 100.0, 0.08);

        // Abrir cuentas en el banco
        banco.abrirCuenta(ca1);
        banco.abrirCuenta(ca2);
        banco.abrirCuenta(cc1);
        banco.abrirCuenta(cc2);
        banco.abrirCuenta(ci1);
        banco.abrirCuenta(ci2);

        // 4) Realizar depósitos y retiros
        System.out.println("\n-- Depósitos y retiros --");
        ca1.depositar(500); // ok
        System.out.println("ca1 saldo después depósito: " + ca1.getSaldo());
        try {
            cc1.retirar(700); // usa límite de crédito (500 - 700 => saldo -200) permitido si <= saldo+limite
            System.out.println("cc1 saldo después retiro: " + cc1.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error retiro cc1: " + e.getMessage());
        }

        // 5) Probar retiro con saldo insuficiente (CuentaAhorros debe lanzar SaldoInsuficienteException si deja saldo < 50)
        try {
            ca1.retirar(1500); // intentaría dejar <50 -> debe lanzar
        } catch (SaldoInsuficienteException e) {
            System.out.println("Prueba retiro insuficiente (ahorros): " + e.getMessage());
        }

        // 6) Probar transferencia exitosa y fallida
        System.out.println("\n-- Transferencias --");
        String origen = ci1.getNumeroCuenta();
        String destino = cc2.getNumeroCuenta();

        try {
            banco.transferir(origen, destino, 1000); // debería funcionar
            System.out.println("Transferencia exitosa. ci1 saldo: " + ci1.getSaldo() + ", cc2 saldo: " + cc2.getSaldo());
        } catch (Exception e) {
            System.out.println("Error transferencia: " + e.getMessage());
        }

        // Transferencia fallida por monto negativo
        try {
            banco.transferir(origen, destino, -50);
        } catch (Exception e) {
            System.out.println("Prueba transferencia monto negativo: " + e.getMessage());
        }

        // Transferencia fallida por insuficiencia
        try {
            banco.transferir(cc2.getNumeroCuenta(), ci2.getNumeroCuenta(), 1000000); // seguramente falla
        } catch (Exception e) {
            System.out.println("Prueba transferencia insuficiente: " + e.getMessage());
        }

        // 7) Probar monto negativo en depositar (CuentaBancaria.depositar lanza MontoInvalidoException)
        System.out.println("\n-- Prueba depósito negativo --");
        try {
            ci2.depositar(-200);
        } catch (MontoInvalidoException e) {
            System.out.println("Depósito negativo: " + e.getMessage());
        }

        // 8) Calcular saldo total del banco
        System.out.println("\n-- Saldo total del banco --");
        try {
            System.out.println("Saldo total: " + banco.obtenerSaldoTotal());
        } catch (IllegalStateException e) {
            System.out.println("Error saldo total: " + e.getMessage());
        }

        // 9) Aplicar intereses a cuentas de ahorro y probar CuentaInactivaException
        System.out.println("\n-- Aplicar intereses a cuentas de ahorro --");
        try {
            banco.aplicarInteresesAhorros();
            System.out.println("Intereses aplicados correctamente.");
            System.out.println("ca1 saldo ahora: " + ca1.getSaldo());
        } catch (CuentaInactivaException e) {
            System.out.println("Cuenta inactiva detectada: " + e.getMessage());
        }

        // 10) Ordenar por saldo y mostrar
        System.out.println("\n--Ordenar por saldo--");
        banco.ordenarPorSaldo();
        banco.mostrarCuentas();
    }
}
