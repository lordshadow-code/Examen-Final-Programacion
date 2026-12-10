import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class CafeteriaUFPSO extends JFrame {

    private static final String ARCHIVO = "cafeteria.dat";

    private ArrayList<Producto> productos;
    private ArrayList<Venta> ventas;
    private ArrayList<Item> carrito;

    private DefaultTableModel modeloInventario;
    private DefaultTableModel modeloCarrito;
    private DefaultTableModel modeloVentas;

    private JTable tablaInventario;
    private JTable tablaCarrito;
    private JTable tablaVentas;

    private JComboBox<Producto> comboProductos;
    private JSpinner cantidad;
    private JLabel lblTotal;

    public CafeteriaUFPSO() {
        productos = new ArrayList<>();
        ventas = new ArrayList<>();
        carrito = new ArrayList<>();

        cargarDatos();

        setTitle("CAFETERIA UFPSO - Caja e Inventario");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Inventario", crearInventario());
        pestanas.addTab("Caja", crearCaja());
        pestanas.addTab("Ventas", crearVentas());
        add(pestanas);

        actualizarTodo();
    }

    static class Producto implements Serializable {
        private static final long serialVersionUID = 1L;
        int id;
        String nombre;
        int precio;
        int stock;

        Producto(int id, String nombre, int precio, int stock) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
        }

        @Override
        public String toString() {
            return nombre + " - $" + precio + " (Stock: " + stock + ")";
        }
    }

    static class Item {
        Producto producto;
        int cantidad;

        Item(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }

        int subtotal() {
            return producto.precio * cantidad;
        }
    }

    static class Venta implements Serializable {
        private static final long serialVersionUID = 1L;
        String fecha;
        String detalle;
        int total;

        Venta(String detalle, int total) {
            this.fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
            this.detalle = detalle;
            this.total = total;
        }
    }

    private JPanel crearInventario() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("INVENTARIO - CAFETERIA UFPSO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(titulo, BorderLayout.NORTH);

        modeloInventario = new DefaultTableModel(
            new String[]{"ID", "Producto", "Precio", "Existencias"}, 0
        );
        tablaInventario = new JTable(modeloInventario);
        panel.add(new JScrollPane(tablaInventario), BorderLayout.CENTER);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar stock");
        JButton btnActualizar = new JButton("Actualizar");

        btnAgregar.addActionListener(e -> agregarStock());
        btnActualizar.addActionListener(e -> actualizarTodo());

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private void agregarStock() {
        int fila = tablaInventario.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }

        int id = (int) modeloInventario.getValueAt(fila, 0);
        Producto producto = buscarProducto(id);
        if (producto == null) return;

        String valor = JOptionPane.showInputDialog(this, "Cantidad que desea agregar:");
        if (valor == null) return;

        try {
            int cantidadAgregar = Integer.parseInt(valor.trim());
            if (cantidadAgregar <= 0) throw new NumberFormatException();

            producto.stock = Math.addExact(producto.stock, cantidadAgregar);
            guardarDatos();
            actualizarTodo();
            JOptionPane.showMessageDialog(this, "Inventario actualizado correctamente");
        } catch (NumberFormatException | ArithmeticException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad positiva válida");
        }
    }

    private JPanel crearCaja() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("CAJA - REGISTRO DE VENTAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel superior = new JPanel();
        comboProductos = new JComboBox<>();
        cantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        JButton btnAgregar = new JButton("Agregar al carrito");
        btnAgregar.addActionListener(e -> agregarCarrito());

        superior.add(new JLabel("Producto:"));
        superior.add(comboProductos);
        superior.add(new JLabel("Cantidad:"));
        superior.add(cantidad);
        superior.add(btnAgregar);

        modeloCarrito = new DefaultTableModel(
            new String[]{"Producto", "Cantidad", "Precio", "Subtotal"}, 0
        );
        tablaCarrito = new JTable(modeloCarrito);

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(superior, BorderLayout.NORTH);
        centro.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);
        panel.add(centro, BorderLayout.CENTER);

        JPanel inferior = new JPanel();
        lblTotal = new JLabel("TOTAL: $0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 22));

        JButton btnEliminar = new JButton("Eliminar producto");
        JButton btnCobrar = new JButton("Finalizar venta");
        btnEliminar.addActionListener(e -> eliminarCarrito());
        btnCobrar.addActionListener(e -> finalizarVenta());

        inferior.add(btnEliminar);
        inferior.add(lblTotal);
        inferior.add(btnCobrar);
        panel.add(inferior, BorderLayout.SOUTH);
        return panel;
    }

    private void agregarCarrito() {
        Producto producto = (Producto) comboProductos.getSelectedItem();
        if (producto == null) return;

        int cantidadSeleccionada = (int) cantidad.getValue();
        int cantidadEnCarrito = 0;

        for (Item item : carrito) {
            if (item.producto.id == producto.id) {
                cantidadEnCarrito = item.cantidad;
                break;
            }
        }

        if (cantidadSeleccionada + cantidadEnCarrito > producto.stock) {
            JOptionPane.showMessageDialog(this, "No hay suficientes existencias");
            return;
        }

        for (Item item : carrito) {
            if (item.producto.id == producto.id) {
                item.cantidad += cantidadSeleccionada;
                actualizarCarrito();
                return;
            }
        }

        carrito.add(new Item(producto, cantidadSeleccionada));
        actualizarCarrito();
    }

    private void eliminarCarrito() {
        int fila = tablaCarrito.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto del carrito");
            return;
        }
        carrito.remove(fila);
        actualizarCarrito();
    }

    private void actualizarCarrito() {
        if (modeloCarrito == null) return;
        modeloCarrito.setRowCount(0);
        int total = 0;

        for (Item item : carrito) {
            int subtotal = item.subtotal();
            total += subtotal;
            modeloCarrito.addRow(new Object[]{
                item.producto.nombre,
                item.cantidad,
                "$" + item.producto.precio,
                "$" + subtotal
            });
        }

        lblTotal.setText("TOTAL: $" + total);
    }

    private void finalizarVenta() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío");
            return;
        }

        int total = 0;
        StringBuilder detalle = new StringBuilder();

        for (Item item : carrito) {
            if (item.cantidad <= 0 || item.cantidad > item.producto.stock) {
                JOptionPane.showMessageDialog(
                    this, "Stock insuficiente de " + item.producto.nombre
                );
                return;
            }
            total = Math.addExact(total, item.subtotal());
            detalle.append(item.producto.nombre)
                   .append(" x ").append(item.cantidad).append(" | ");
        }

        int opcion = JOptionPane.showConfirmDialog(
            this,
            "Total de la venta: $" + total + "\n¿Desea confirmar la venta?",
            "Confirmar pago",
            JOptionPane.YES_NO_OPTION
        );

        if (opcion != JOptionPane.YES_OPTION) return;

        for (Item item : carrito) {
            item.producto.stock -= item.cantidad;
        }

        ventas.add(new Venta(detalle.toString(), total));
        guardarDatos();
        carrito.clear();
        actualizarTodo();

        JOptionPane.showMessageDialog(
            this, "VENTA REGISTRADA CORRECTAMENTE\nTotal: $" + total
        );
    }

    private JPanel crearVentas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("HISTORIAL DE VENTAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(titulo, BorderLayout.NORTH);

        modeloVentas = new DefaultTableModel(
            new String[]{"Fecha", "Productos vendidos", "Total"}, 0
        );
        tablaVentas = new JTable(modeloVentas);
        panel.add(new JScrollPane(tablaVentas), BorderLayout.CENTER);

        JButton actualizar = new JButton("Actualizar historial");
        actualizar.addActionListener(e -> actualizarVentas());
        panel.add(actualizar, BorderLayout.SOUTH);
        return panel;
    }

    private void actualizarInventario() {
        modeloInventario.setRowCount(0);
        for (Producto producto : productos) {
            modeloInventario.addRow(new Object[]{
                producto.id, producto.nombre, "$" + producto.precio, producto.stock
            });
        }
    }

    private void actualizarCombo() {
        if (comboProductos == null) return;
        Object seleccionado = comboProductos.getSelectedItem();
        comboProductos.removeAllItems();

        for (Producto producto : productos) {
            comboProductos.addItem(producto);
        }

        if (seleccionado instanceof Producto) {
            Producto anterior = buscarProducto(((Producto) seleccionado).id);
            if (anterior != null) comboProductos.setSelectedItem(anterior);
        }
    }

    private void actualizarVentas() {
        modeloVentas.setRowCount(0);
        for (Venta venta : ventas) {
            modeloVentas.addRow(new Object[]{
                venta.fecha, venta.detalle, "$" + venta.total
            });
        }
    }

    private void actualizarTodo() {
        if (modeloInventario != null) actualizarInventario();
        if (comboProductos != null) actualizarCombo();
        if (modeloVentas != null) actualizarVentas();
        if (modeloCarrito != null) actualizarCarrito();
    }

    private Producto buscarProducto(int id) {
        for (Producto producto : productos) {
            if (producto.id == id) return producto;
        }
        return null;
    }

    private void guardarDatos() {
        try (ObjectOutputStream salida =
                 new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            salida.writeObject(productos);
            salida.writeObject(ventas);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                this, "Error al guardar los datos: " + e.getMessage()
            );
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        File archivo = new File(ARCHIVO);

        if (archivo.exists()) {
            try (ObjectInputStream entrada =
                     new ObjectInputStream(new FileInputStream(archivo))) {
                productos = (ArrayList<Producto>) entrada.readObject();
                ventas = (ArrayList<Venta>) entrada.readObject();
                return;
            } catch (IOException | ClassNotFoundException | ClassCastException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "No se pudieron cargar los datos. Se iniciará un inventario nuevo."
                );
                productos.clear();
                ventas.clear();
            }
        }

        productos.add(new Producto(1, "Café helado", 4500, 30));
        productos.add(new Producto(2, "Sándwich de pollo", 7000, 20));
        productos.add(new Producto(3, "Desayuno de la casa", 8000, 15));
        productos.add(new Producto(4, "Soda de maracuyá", 5000, 25));
        guardarDatos();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CafeteriaUFPSO ventana = new CafeteriaUFPSO();
            ventana.setVisible(true);
        });
    }
}
