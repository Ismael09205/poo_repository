public class CuentaCorriente extends CuentaBancaria{
    private double limiteCredito;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limiteCredito) {
        super(numeroCuenta, titular, saldo);
        if(limiteCredito<0){
            throw new IllegalArgumentException("El monto del credito no puede ser menor que 0");
        }
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        super.retirar(monto);
        if(monto<=0){
            throw new MontoInvalidoException("El monto es invalido");
        }
        if(monto>(getSaldo()+limiteCredito)){
            throw new SaldoInsuficienteException("El saldo es insuficiente");
        }
        double total=getSaldo()-monto;
        setSaldo(total);
    }
}
