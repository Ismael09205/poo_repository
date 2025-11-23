public class CuentaAhorros extends CuentaBancaria{
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        if(tasaInteres<0 || tasaInteres>1){
            throw new IllegalArgumentException("Tasa de interes fuera del rango");
        }
        this.tasaInteres = tasaInteres;
    }
    public void aplicarInteres(){
        double saldo = getSaldo() + (getSaldo() * tasaInteres);
        setSaldo(saldo);
    }
    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if(monto<0){
            throw new MontoInvalidoException("Monto invalido");
        }
        if((getSaldo()-monto)<50){
            throw new SaldoInsuficienteException("Fondos insuficientes");
        }
        double retirar=getSaldo()-monto;
        setSaldo(retirar);

    }
}
