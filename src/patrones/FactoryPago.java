package patrones;

public class FactoryPago {
	//Métdodo que crea el pago
	 public static Pago crearPago(String tipo, String dato) {
	        if (tipo == null) return null;
	        switch (tipo) {
	            case "Tarjeta": return new PagoTarjeta(dato);
	            case "SINPE Móvil": return new PagoSinpe(dato);
	            default: return null;
	        }
	    }
}
