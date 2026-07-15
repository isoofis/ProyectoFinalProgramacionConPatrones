package capaPresentacion;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import capaDatos.ConexionBD;

public class FrmLogin extends JFrame {
	
	public FrmLogin() {

    	// FRAME
        setTitle("Inicio Sesión"); //titulo
        
        // POSISION
        Toolkit mipantalla=Toolkit.getDefaultToolkit();
		Dimension tamanoPantalla=mipantalla.getScreenSize();
		int alturaPantalla=tamanoPantalla.height;
		int anchoPantalla=tamanoPantalla.width;
		setSize(anchoPantalla/2, alturaPantalla/2); //Se divide entre dos para colocarlo en el centro
		setLocation(anchoPantalla/4, alturaPantalla/4);  //Se divide entre 4 para colocarlo en un cuanto de la pantalla
      
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//cuando le da en la x termina el programa
        setLayout(null);

        // USUARIO
        
        // TEXTO "Usuario:"
        JLabel lblUser = new JLabel("Usuario:");//texto
        lblUser.setBounds(120, 40, 100, 30);//posision
        add(lblUser);

        // CAMPO PARA USUARIO
        JTextField txtUser = new JTextField(); //campo para escribir
        txtUser.setBounds(200, 40, 200, 30);//posision
        add(txtUser);

        // CONTRASEÑA
        
        // TEXTO "Contraseña:"
        JLabel lblPass = new JLabel("Contraseña:");//texto
        lblPass.setBounds(120, 90, 100, 30);//posision
        add(lblPass);

        // CAMPO PARA CONTRASEÑA
        JPasswordField txtPass = new JPasswordField(); //campo para escribir
        txtPass.setBounds(200, 90, 200, 30);//posision
        add(txtPass);

        //LOGIN 
        
        // BOTON LOGIN
        JButton btnLogin = new JButton("Iniciar Sesión");//boton iniciar sesion
        btnLogin.setBounds(200, 140, 150, 40);//posision
        add(btnLogin);

        // ACCION DEL BOTON
        btnLogin.addActionListener(e -> {
            String usuario = txtUser.getText(); //trae el usuario
            String clave = String.valueOf(txtPass.getPassword()); //trae la contra

            //si el usuario y la clave son correctos se abre
            if (validarUsuario(usuario, clave)) {
                // Abrir menú
                FrmPrincipal prin = new FrmPrincipal();
                prin.setVisible(true);//lo hace visible
                dispose();
            } else { //sino se manda un mensaje de error
                JOptionPane.showMessageDialog(null,
                        "Usuario o contraseña incorrectos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    // MÉTODO PARA VALIDAR USUARIO	
    private boolean validarUsuario(String usuario, String clave) {
        try {
            Connection cn = ConexionBD.getConexion();
            PreparedStatement pst = cn.prepareStatement(
                "SELECT * FROM usuario WHERE NombreUsuario=? AND Contrasena=?" //trae los verdaderos datos de la bd
            );
            pst.setString(1, usuario);
            pst.setString(2, clave);

            ResultSet rs = pst.executeQuery();

            return rs.next(); // Si encuentra usuario = true

        } catch (Exception e) { //sino da mensaje de error
            System.out.println("Error al validar usuario: " + e);
            return false; //devuelve un falso
        }
    }

    //MAIN QUE INICIA EL PROGRAMA ABRIENDO EL LOGIN
    public static void main(String[] args) {
        FrmLogin login = new FrmLogin();
        login.setVisible(true); //lo hace visible
    }
}

