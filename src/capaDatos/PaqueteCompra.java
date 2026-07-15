package capaDatos;

import java.io.Serializable;

// Paquete de información que viaja del Cliente al Servidor.
// Similar a PaqueteEnvio de las diapositivas, pero con datos del proyecto.
public class PaqueteCompra implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombreCliente;
    private String supermercado;
    private String productos;   // texto con lista de productos
    private String total;       // lo manejo como String para simplificar
    private String metodoPago;
    private String ipCliente;   // IP desde donde se envía

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getSupermercado() {
        return supermercado;
    }

    public void setSupermercado(String supermercado) {
        this.supermercado = supermercado;
    }

    public String getProductos() {
        return productos;
    }

    public void setProductos(String productos) {
        this.productos = productos;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getIpCliente() {
        return ipCliente;
    }

    public void setIpCliente(String ipCliente) {
        this.ipCliente = ipCliente;
    }
}
