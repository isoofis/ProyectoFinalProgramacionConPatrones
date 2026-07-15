package capaDatos;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

	//Define los datos de la BD
    private static final String URL = "jdbc:mysql://localhost:3306/CheckOut";
    private static final String USER = "root";
    private static final String PASS = "123";

    //Hace la conexión
    public static Connection getConexion() {
        try {
        	//Busca la BD por su nombre y termina de poner sus datos
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
        	//Muestra mensaje de error
            System.out.println("Error en la conexión: " + e.getMessage());
            return null;
        }
    }
}
