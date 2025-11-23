public class CuentaInversion extends CuentaBancaria{
    private double montoMInimo;
    private double rendimientoAnual;

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double montoMInimo, double rendimientoAnual) {
        super(numeroCuenta, titular, saldo);
        if(montoMInimo<0){
            throw new IllegalArgumentException("Ingrese un monto valido");
        }
        if(rendimientoAnual<=0){
            throw new IllegalArgumentException("Ingrese un rendimiento valido");
        }

        this.montoMInimo = montoMInimo;
        this.rendimientoAnual = rendimientoAnual;
    }
    public double calcularRendimiento(){
        return getSaldo()*(rendimientoAnual/12);
    }
    public double calcularRendimiento(int meses){
        return getSaldo()*(rendimientoAnual/12)*meses;
    }
    @Override
    public void depositar(double monto) {
        super.depositar(monto);
        if(monto<montoMInimo){
            throw new MontoInvalidoException("El monto es invalido");
        }
    }
}
