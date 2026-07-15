package capaDatos;

public class Productos {

	//Variables
    private String codigo;      
    private String nombre;      
    private double precioBase;  
    private double iva;         
    private double descuento;   

    //Constructor
    public Productos(String codigo, String nombre,
                     double precioBase, double iva, double descuento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.iva = iva;
        this.descuento = descuento;
    }

    // Método de calcular el precio final
    public double calcularPrecioFinal() {
        double precioConDescuento = precioBase - (precioBase * descuento / 100.0);
        double precioConIva = precioConDescuento * (1 + iva / 100.0);
        return precioConIva;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public double getIva() { return iva; }
    public double getDescuento() { return descuento; }

    
    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
