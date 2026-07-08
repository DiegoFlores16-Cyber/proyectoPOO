import java.awt.*;
import java.util.List;
import javax.swing.*;

public class MainFrame extends JFrame {

    private ReservasPanel reservasPanel;

    public MainFrame(List<ReservasDeCanchas> reservas) {
        // Configuración de la ventana
        setTitle("Sistema de Reservas de Canchas");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 580));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centra en pantalla
        setLayout(new BorderLayout());

        // Crear los paneles
        reservasPanel = new ReservasPanel(reservas);
        SidebarPanel sidebar   = new SidebarPanel(this, reservasPanel);
        StatusBar    statusBar = new StatusBar();

        // Ensamblar todo
        add(sidebar,       BorderLayout.WEST);
        add(reservasPanel, BorderLayout.CENTER);
        add(statusBar,     BorderLayout.SOUTH);
    }
}