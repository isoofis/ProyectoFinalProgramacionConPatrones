package capaPresentacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import patrones.*;
import capaNegocios.CarritoCompra;
import capaDatos.Productos;
import javax.swing.table.DefaultTableModel;

public class FrmPago extends JDialog {

    private JComboBox<String> cmbTipoPago;
    private JTextField txtDato;
    private JLabel lblMonto;
    private double monto;
    private boolean pagoRealizado = false;
    private JTextField txtNombre, txtNumeroTarjeta, txtFecha, txtCVV, txtCorreo;
    private JTable tablaFactura;
    private DefaultTableModel modeloFactura;
    private JLabel lblSubtotal, lblIva, lblTotal;
    private CarritoCompra carrito;

    public FrmPago(JFrame owner, CarritoCompra carrito) {
        super(owner, "Pago electrónico", true);
        this.carrito = carrito;
        this.monto = carrito.calcularTotal();
        inicializarComponentes();
        setLocationRelativeTo(owner);
    }

    //Inicializa el Frame
    private void inicializarComponentes() {
        setSize(750, 500);
        setLayout(new BorderLayout(10,10));

        // FORMULARIO DE PAGO 
        JPanel pnlDatos = new JPanel(new GridLayout(7,2,5,5)); //Crea el panel

        // Crea el espacio para el nombre del titular
        pnlDatos.add(new JLabel("Nombre del titular:"));
        txtNombre = new JTextField();
        pnlDatos.add(txtNombre);

        // Crea el espacio para el tipo de tarjeta
        pnlDatos.add(new JLabel("Tipo de tarjeta:"));
        cmbTipoPago = new JComboBox<>(new String[]{"Visa","MasterCard","American Express","SINPE"});
        pnlDatos.add(cmbTipoPago);

        // Crea el espacio para el número (tarjeta / Teléfono)
        pnlDatos.add(new JLabel("Número de tarjeta / Teléfono:"));
        txtNumeroTarjeta = new JTextField();
        pnlDatos.add(txtNumeroTarjeta);

        // Crea el espacio para la fecha de vencimiento
        pnlDatos.add(new JLabel("Fecha vencimiento (MM/AA):"));
        txtFecha = new JTextField();
        pnlDatos.add(txtFecha);

        // Crea el espacio para el código de seguridad
        pnlDatos.add(new JLabel("CVV:"));
        txtCVV = new JTextField();
        pnlDatos.add(txtCVV);

        // Crea el espacio para el correo
        pnlDatos.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        pnlDatos.add(txtCorreo);

        add(pnlDatos, BorderLayout.WEST); //Lo posisiona a la izquierda del contenedor

        // FACTURA
        String[] columnas = {"Producto","Precio"}; //Columna de producto y precio
        modeloFactura = new DefaultTableModel(null, columnas);
        tablaFactura = new JTable(modeloFactura);

        cargarFactura();

        JScrollPane scroll = new JScrollPane(tablaFactura);

        JPanel pnlFactura = new JPanel(new BorderLayout());
        pnlFactura.setBorder(BorderFactory.createTitledBorder("Factura"));
        pnlFactura.add(scroll, BorderLayout.CENTER);

        // Totales
        JPanel pnlTotales = new JPanel(new GridLayout(3,2));
        double subtotal = monto;
        double iva = subtotal * 0.13;
        double total = subtotal + iva;

        lblSubtotal = new JLabel("₡ " + subtotal);
        lblIva = new JLabel("₡ " + iva);
        lblTotal = new JLabel("₡ " + total);

        //Subtotal
        pnlTotales.add(new JLabel("Subtotal:"));
        pnlTotales.add(lblSubtotal);

        //IVA
        pnlTotales.add(new JLabel("IVA (13%):"));
        pnlTotales.add(lblIva);

        //Total
        pnlTotales.add(new JLabel("TOTAL:"));
        pnlTotales.add(lblTotal);

        pnlFactura.add(pnlTotales, BorderLayout.SOUTH);

        add(pnlFactura, BorderLayout.CENTER);

        // BOTONES
        JPanel pnlButtons = new JPanel();

        JButton btnPagar = new JButton("Confirmar pago");
        JButton btnCancelar = new JButton("Cancelar");

        pnlButtons.add(btnPagar);
        pnlButtons.add(btnCancelar);

        add(pnlButtons, BorderLayout.SOUTH);

        btnPagar.addActionListener(e -> procesarPago());
        btnCancelar.addActionListener(e -> dispose());
    }
    
    // Método que carga la factura
    private void cargarFactura(){
        modeloFactura.setRowCount(0);

        for(Productos p : carrito.getProductos()){
            modeloFactura.addRow(new Object[]{
                p.getNombre(),
                "₡ " + p.calcularPrecioFinal()
            });
        }
    }


    //Método de procesar pago
    private void procesarPago() {
    	
    	//Si los espacios están vacios manda un error
        if(txtNombre.getText().isEmpty() || 
           txtNumeroTarjeta.getText().isEmpty() ||
           txtFecha.getText().isEmpty() ||
           txtCVV.getText().isEmpty() ||
           txtCorreo.getText().isEmpty()){

            JOptionPane.showMessageDialog(this,
              "Complete todos los datos",
              "Error",
              JOptionPane.ERROR_MESSAGE);
            return;
        }

        //Confirma que el numero de tarjeta sea del largo correcto
        if(txtNumeroTarjeta.getText().length() < 8){
            JOptionPane.showMessageDialog(this,"Número inválido");
            return;
        }
        //Confirma que el código de seguridad sea del largo correcto
        if(txtCVV.getText().length() != 3){
            JOptionPane.showMessageDialog(this,"CVV inválido");
            return;
        }

        //Mustra mensaje de confirmación del pago
        JOptionPane.showMessageDialog(this,
          "PAGO APROBADO\n" +
          "Cliente: " + txtNombre.getText() +
          "\nTotal pagado: " + lblTotal.getText(),
          "Pago exitoso",
          JOptionPane.INFORMATION_MESSAGE
        );

        carrito.vaciar(); // Limpia carrito después del pago
        pagoRealizado = true;
        dispose();
    }


    public boolean isPagoRealizado() {
        return pagoRealizado;
    }
}
