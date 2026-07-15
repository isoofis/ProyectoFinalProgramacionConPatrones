package patrones;

public class PagoSinpe implements Pago{
	 private String telefono;

	    public PagoSinpe(String telefono) {
	        this.telefono = telefono;
	    }

	    public boolean procesarPago(double monto) {
	        System.out.println("Pago por SINPE Móvil: ₡" + monto);
	        return true;
	    }

	    public String getDescripcion() {
	        return "Pago con SINPE Móvil";
	    }
}
