package capaPresentacion;

import capaDatos.PaqueteCompra;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.Socket;
import javax.swing.*;

public class FrmClienteCheckOut extends JFrame {

    private JTextField txtCliente;
    private JTextField txtSupermercado;
    private JTextArea txtProductos;
    private JTextField txtTotal;
    private JComboBox<String> cbMetodoPago;
    private JTextField txtIpServidor;

    public FrmClienteCheckOut() {
        setTitle("Cliente CheckOut - App Supermercado");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Para no cerrar toda la app

        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 5, 5));

        panelCampos.add(new JLabel("Nombre cliente:"));
        txtCliente = new JTextField();
        panelCampos.add(txtCliente);

        panelCampos.add(new JLabel("Supermercado / Sucursal:"));
        txtSupermercado = new JTextField("Supermercado X");
        panelCampos.add(txtSupermercado);

        panelCampos.add(new JLabel("Total (₡):"));
        txtTotal = new JTextField();
        panelCampos.add(txtTotal);

        panelCampos.add(new JLabel("Método de pago:"));
        cbMetodoPago = new JComboBox<>(new String[]{"Tarjeta", "Efectivo", "SINPE"});
        panelCampos.add(cbMetodoPago);

        panelCampos.add(new JLabel("IP Servidor:"));
        txtIpServidor = new JTextField("127.0.0.1");
        panelCampos.add(txtIpServidor);

        add(panelCampos, BorderLayout.NORTH);

        txtProductos = new JTextArea();
        txtProductos.setBorder(
                BorderFactory.createTitledBorder("Productos (uno por línea)")
        );
        add(new JScrollPane(txtProductos), BorderLayout.CENTER);

        JButton btnEnviar = new JButton("Enviar compra");
        btnEnviar.addActionListener((ActionEvent e) -> enviarCompra());
        add(btnEnviar, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void enviarCompra() {
        try {
            String ipServidor = txtIpServidor.getText().trim();
            Socket socket = new Socket(ipServidor, 9090);

            PaqueteCompra paquete = new PaqueteCompra();
            paquete.setNombreCliente(txtCliente.getText().trim());
            paquete.setSupermercado(txtSupermercado.getText().trim());
            paquete.setProductos(txtProductos.getText());
            paquete.setTotal(txtTotal.getText().trim());
            paquete.setMetodoPago((String) cbMetodoPago.getSelectedItem());

            // IP local del cliente
            String ipCliente = InetAddress.getLocalHost().getHostAddress();
            paquete.setIpCliente(ipCliente);

            ObjectOutputStream salida =
                    new ObjectOutputStream(socket.getOutputStream());
            salida.writeObject(paquete);

            salida.close();
            socket.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Compra enviada correctamente al servidor.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al enviar la compra: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}