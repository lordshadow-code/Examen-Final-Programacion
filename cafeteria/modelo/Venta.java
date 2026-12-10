package cafeteria.modelo;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Venta implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String fecha;
    private final String detalle;
    private final int total;

    public Venta(String detalle, int total) {
        this.fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
        this.detalle = detalle;
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public String getDetalle() {
        return detalle;
    }

    public int getTotal() {
        return total;
    }
}
