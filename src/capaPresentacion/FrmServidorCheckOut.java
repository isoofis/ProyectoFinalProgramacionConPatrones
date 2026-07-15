package capaPresentacion;

import capaDatos.PaqueteCompra;
import java.awt.BorderLayout;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class FrmServidorCheckOut extends JFrame implements Runnable {

    private JTextArea areaMensajes;

    public FrmServidorCheckOut() {
        setTitle("Servidor CheckOut - Supermercado");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Para no cerrar toda la app

        areaMensajes = new JTextArea();
        areaMensajes.setEditable(false);

        add(new JScrollPane(areaMensajes), BorderLayout.CENTER);

        setVisible(true);

        // Hilo en segundo plano a la espera permanente
        Thread hiloServidor = new Thread(this);
        hiloServidor.start();
    }

    @Override
    public void run() {
        try {
            // ServerSocket en el puerto 9090
            ServerSocket servidor = new ServerSocket(9090);
            areaMensajes.append("Servidor iniciado en el puerto 9090...\n");

            while (true) {
                Socket socket = servidor.accept();

                ObjectInputStream entrada =
                        new ObjectInputStream(socket.getInputStream());

                PaqueteCompra paquete =
                        (PaqueteCompra) entrada.readObject();

                areaMensajes.append("\n=== NUEVA COMPRA ===\n");
                areaMensajes.append("Cliente: " + paquete.getNombreCliente() + "\n");
                areaMensajes.append("Supermercado: " + paquete.getSupermercado() + "\n");
                areaMensajes.append("IP Cliente: " + paquete.getIpCliente() + "\n");
                areaMensajes.append("Método de pago: " + paquete.getMetodoPago() + "\n");
                areaMensajes.append("Total: " + paquete.getTotal() + "\n");
                areaMensajes.append("Productos:\n" + paquete.getProductos() + "\n");

                socket.close();
            }

        } catch (Exception e) {
            areaMensajes.append("Error en el servidor: " + e.getMessage() + "\n");
        }
    }
}
