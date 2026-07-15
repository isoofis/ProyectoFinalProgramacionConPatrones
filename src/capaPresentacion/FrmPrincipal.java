package capaPresentacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import capaDatos.*;
import capaNegocios.*;

public class FrmPrincipal extends JFrame {

    private JTextField txtCodigo;
    private JLabel lblTotal;
    private DefaultTableModel modelo;
    private CarritoCompra carrito = new CarritoCompra();
    private Inventario inventario = Inventario.getInstancia();

    public FrmPrincipal() {
        //Inicializa el Frame
        super("CheckOut - Programación con Patrones");
        inicializarComponentes();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        // Panel para ingresar código
        JPanel pnlNorte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlNorte.add(new JLabel("Código de producto:"));
        txtCodigo = new JTextField(15);
        pnlNorte.add(txtCodigo);

        //Botón de agregar al carrito
        JButton btnAgregar = new JButton("Agregar al carrito");
        pnlNorte.add(btnAgregar);

        //Botón de Eliminar artículo seleccionado
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        pnlNorte.add(btnEliminar);

        add(pnlNorte, BorderLayout.NORTH);

        // Tabla con productos del carrito 
        String[] columnas = {"Código", "Nombre", "Precio base", "Descuento (%)", "IVA (%)", "Precio final"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // solo lectura
            }
        };
        JTable tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Total y botones
        JPanel pnlSur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlSur.add(new JLabel("Total: "));
        lblTotal = new JLabel("₡ 0.00");
        pnlSur.add(lblTotal);

        JButton btnPagar = new JButton("Pagar");
        JButton btnVaciar = new JButton("Vaciar carrito");
        JButton btnAcerca = new JButton("Acerca de");

        // 🔹 NUEVOS BOTONES PARA SOCKETS
        JButton btnServidor = new JButton("Abrir Servidor CheckOut");
        JButton btnCliente = new JButton("Abrir Cliente CheckOut");

        pnlSur.add(btnVaciar);
        pnlSur.add(btnPagar);
        pnlSur.add(btnAcerca);
        pnlSur.add(btnServidor);
        pnlSur.add(btnCliente);

        add(pnlSur, BorderLayout.SOUTH);

        // Eventos
        btnAgregar.addActionListener(e -> agregarProductoPorCodigo());
        btnEliminar.addActionListener(e -> eliminarProductoSeleccionado(tabla));
        btnVaciar.addActionListener(e -> vaciarCarrito());
        btnPagar.addActionListener(e -> realizarPago());
        btnAcerca.addActionListener(e -> mostrarAcercaDe());

        // 🔹 EVENTOS NUEVOS: abrir las ventanas de sockets
        btnServidor.addActionListener(e -> new FrmServidorCheckOut());
        btnCliente.addActionListener(e -> new FrmClienteCheckOut());

        // ENTER en el campo código
        txtCodigo.addActionListener(e -> agregarProductoPorCodigo());
    }

    //Método para agregar el producto por medio del código
    private void agregarProductoPorCodigo() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Digite el código del producto.",
                    "Código vacío",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //Busca el producto y si no está manda un error
        Productos p = inventario.buscarPorCodigo(codigo);
        if (p == null) {
            JOptionPane.showMessageDialog(this,
                    "No se encontró un producto con ese código.",
                    "Producto no encontrado",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //Actualiza la tabla con el producto
        carrito.agregarProducto(p);
        agregarProductoATabla(p);
        actualizarTotal();
        txtCodigo.setText("");
        txtCodigo.requestFocus();
    }

    //Método de agregar un producto a la tabla
    private void agregarProductoATabla(Productos p) {
        Object[] fila = {
                p.getCodigo(),
                p.getNombre(),
                p.getPrecioBase(),
                p.getDescuento(),
                p.getIva(),
                String.format("%.2f", p.calcularPrecioFinal())
        };
        modelo.addRow(fila);
    }

    //Método que elimina el producto seleccionado
    private void eliminarProductoSeleccionado(JTable tabla) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una fila para eliminar.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        carrito.eliminarProducto(fila);
        modelo.removeRow(fila);
        actualizarTotal();
    }

    //Método para vaciar el carrito
    private void vaciarCarrito() {
        if (carrito.estaVacio()) return;

        int resp = JOptionPane.showConfirmDialog(this,
                "¿Desea vaciar todo el carrito?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (resp == JOptionPane.YES_OPTION) {
            carrito.vaciar();
            modelo.setRowCount(0);
            actualizarTotal();
        }
    }

    //Método para actualizar el total
    private void actualizarTotal() {
        double total = carrito.calcularTotal();
        lblTotal.setText(String.format("₡ %.2f", total));
    }

    //Método para realizar el pago
    private void realizarPago() {
        if (carrito.estaVacio()) {
            JOptionPane.showMessageDialog(this,
                    "El carrito está vacío.",
                    "Sin productos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // le pasa el carrito completo, no solo el total
        FrmPago dlg = new FrmPago(this, carrito);
        dlg.setVisible(true);

        if (dlg.isPagoRealizado()) {
            carrito.vaciar();
            modelo.setRowCount(0);
            actualizarTotal();
        }
    }

    //Muestra el acerca de (Botón)
    private void mostrarAcercaDe() {
        String texto = """
                ¿Cansado de la forma antigua de comprar? ¡Tu nueva app está aquí para convertir el súper en una misión rápida y sin filas eternas! Solo sigue estos pasos:

                1. ¡Regístrate!
                   Antes de que puedas ser un maestro de las compras, necesitamos conocerte.
                   ¿Prefieres la vieja escuela? Regístrate en persona en tu supermercado favorito.
                   ¿Eres un alma digital? Hazlo en línea desde la comodidad de tu sillón.

                2. ¡A Iniciar Sesión!
                   Ya tienes tu pase. Ahora, usa esos datos que creaste e inicia sesión.
                   Usuario y Contraseña... ¡Adelante!

                3. ¡Añade Productos!
                   ¡Aquí viene lo divertido! Olvídate de meter cosas al carrito sin ton ni son. Con tu app, serás un cazador de códigos.
                   Busca el código de barras del producto.
                   Escríbelo en el espacio designado.
                   ¡Pling! Producto añadido. Repite hasta que tu lista esté satisfecha.

                4. ¡A Pagar sin Estrés!
                   Llegó el momento de la verdad, pero tranquilo, ¡es rápido! No aceptamos billetes arrugados, solo métodos cool y digitales:
                       -> Sinpe Móvil: Rápido y fácil.
                       -> Tarjeta (Crédito/Débito): El clásico confiable.

                ¡Y eso es todo! Tu compra está hecha, empacada y lista para ir contigo a casa. ¡Disfruta de más tiempo libre gracias a tu app!
                """;
        JOptionPane.showMessageDialog(this, texto,
                "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }
}