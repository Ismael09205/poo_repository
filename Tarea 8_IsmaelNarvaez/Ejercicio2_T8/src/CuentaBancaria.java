public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        if(numeroCuenta==null || numeroCuenta.isEmpty()){
            throw new IllegalArgumentException("El campo esta vacio o es nulo");
        }
        if(saldo<0){
            throw new IllegalArgumentException("El saldo no puede ser menor que cero");
        }

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo=saldo;
    }
    public void depositar(double monto){
        saldo+=monto;
    }
    public void retirar (double monto) throws SaldoInsuficienteException{
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a retirar debe ser mayor que 0.");
        }
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Saldo: " + saldo + ", intento retirar: " + monto);
        }
        this.saldo -= monto;
    }

    @Override
    public String toString() {
        return "CuentaBancaria\n" +
                "\nNumero de Cuenta: " + numeroCuenta +
                "\nTitular: " + titular  +
                "\nSaldo: " + saldo;
    }
}
