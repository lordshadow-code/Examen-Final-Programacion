import cafeteria.interfaz.VentanaCafeteria;

import javax.swing.SwingUtilities;

public class CafeteriaUFPSO {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaCafeteria ventana = new VentanaCafeteria();
            ventana.setVisible(true);
        });
    }
}
