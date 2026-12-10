package cafeteria.datos;

import cafeteria.modelo.Producto;
import cafeteria.modelo.Venta;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.util.ArrayList;

public class RepositorioCafeteria {
    private static final String ARCHIVO = "cafeteria.dat";

    public Estado cargar() throws IOException, ClassNotFoundException {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            Estado inicial = crearEstadoInicial();
            guardar(inicial);
            return inicial;
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                 new FileInputStream(archivo)) {
                     @Override
                     protected ObjectStreamClass readClassDescriptor()
                             throws IOException, ClassNotFoundException {
                         ObjectStreamClass descriptor = super.readClassDescriptor();
                         if ("CafeteriaUFPSO$Producto".equals(descriptor.getName())) {
                             return ObjectStreamClass.lookup(Producto.class);
                         }
                         if ("CafeteriaUFPSO$Venta".equals(descriptor.getName())) {
                             return ObjectStreamClass.lookup(Venta.class);
                         }
                         return descriptor;
                     }
                 }) {
            ArrayList<Producto> productos = leerProductos(entrada.readObject());
            ArrayList<Venta> ventas = leerVentas(entrada.readObject());
            return new Estado(productos, ventas);
        }
    }

    private ArrayList<Producto> leerProductos(Object datos) throws IOException {
        if (!(datos instanceof ArrayList<?>)) {
            throw new IOException("El inventario guardado tiene un formato inválido.");
        }

        ArrayList<Producto> productos = new ArrayList<>();
        for (Object dato : (ArrayList<?>) datos) {
            if (dato instanceof Producto) {
                productos.add((Producto) dato);
            } else {
                throw new IOException("Se encontró un producto guardado inválido.");
            }
        }
        return productos;
    }

    private ArrayList<Venta> leerVentas(Object datos) throws IOException {
        if (!(datos instanceof ArrayList<?>)) {
            throw new IOException("El historial guardado tiene un formato inválido.");
        }

        ArrayList<Venta> ventas = new ArrayList<>();
        for (Object dato : (ArrayList<?>) datos) {
            if (dato instanceof Venta) {
                ventas.add((Venta) dato);
            } else {
                throw new IOException("Se encontró una venta guardada inválida.");
            }
        }
        return ventas;
    }

    public void guardar(Estado estado) throws IOException {
        try (ObjectOutputStream salida =
                 new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            salida.writeObject(estado.getProductos());
            salida.writeObject(estado.getVentas());
        }
    }

    public Estado crearEstadoInicial() {
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1, "Café helado", 4500, 30));
        productos.add(new Producto(2, "Sándwich de pollo", 7000, 20));
        productos.add(new Producto(3, "Desayuno de la casa", 8000, 15));
        productos.add(new Producto(4, "Soda de maracuyá", 5000, 25));
        return new Estado(productos, new ArrayList<Venta>());
    }

    public static class Estado {
        private final ArrayList<Producto> productos;
        private final ArrayList<Venta> ventas;

        public Estado(ArrayList<Producto> productos, ArrayList<Venta> ventas) {
            this.productos = productos;
            this.ventas = ventas;
        }

        public ArrayList<Producto> getProductos() {
            return productos;
        }

        public ArrayList<Venta> getVentas() {
            return ventas;
        }
    }
}
