package patrones;

public class PagoTarjeta implements Pago{
	private String numeroTarjeta;

    public PagoTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public boolean procesarPago(double monto) {
        System.out.println("Pago con tarjeta: ₡" + monto);
        return true;
    }

    public String getDescripcion() {
        return "Pago con Tarjeta";
    }
}
