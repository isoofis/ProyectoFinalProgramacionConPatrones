package capaDatos;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class Inventario {

    // Instancia única
    private static Inventario instancia;
    
    // Lista de productos disponibles
    private List<Productos> productos;

    //Constructor privado: evita crear nuevas instancias desde fuera
    private Inventario() {
            cargarProductosDesdeBD();
    }

    //Punto de acceso global a la instancia única
    public static Inventario getInstancia() {
        if (instancia == null) {
            instancia = new Inventario();
        }
        return instancia;
    }

    //Carga los datos que están en la BD
    private void cargarProductosDesdeBD() {
        productos = new ArrayList<>(); //Crea una lista

        try (Connection conn = ConexionBD.getConexion(); //Conecta con la BD
             var stmt = conn.createStatement();
             var rs = stmt.executeQuery(
                 "SELECT p.IDProducto, p.NombreProducto, p.PrecioBase, p.IVA, p.Descuento " +
                 "FROM Producto p")) { //Trae las categorías

        	//Ordena las categorías en la lista
            while (rs.next()) {
                productos.add(new Productos(
                        rs.getString("IDProducto"),
                        rs.getString("NombreProducto"),
                        rs.getDouble("PrecioBase"),
                        rs.getDouble("IVA"),
                        rs.getDouble("Descuento")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error cargando productos: " + e.getMessage()); 
            //Sino carga un error
        }
    }


    // Devuelve todos los productos del inventario
    public List<Productos> getProductos() {
        return productos;
    }

    //Agrega un nuevo producto al inventario
    public void agregarProducto(Productos p) {
        if (p != null) {
            productos.add(p);
        }
    }

    //Busca un producto por su código (IDProducto)
    public Productos buscarPorCodigo(String codigo) {
        for (Productos p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }
   
}
