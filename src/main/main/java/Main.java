import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        
        SwingUtilities.invokeLater(() -> {

            List<ReservasDeCanchas> reservas = cargarDatos();
            MainFrame frame = new MainFrame(reservas);
            frame.setVisible(true);

        });
    }

    
    private static List<ReservasDeCanchas> cargarDatos() {
        List<ReservasDeCanchas> lista = new ArrayList<>();
        
        return lista;
    }
}