package capaDatos;

//Confirma la conexión a la BD
public class TestBD {
    public static void main(String[] args) {
    	
    	//Si la conexión no es nula muestra confirmación de conexión
        if (ConexionBD.getConexion() != null) {
       
            System.out.println("Conectado correctamente a MySQL");
            
        } else { //Si es nula muestra un mensjae de error
        	
            System.out.println("Error de conexión a MYSQL");
        }
    }
}

