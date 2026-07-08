import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class StatusBar extends JPanel {

    private JLabel relojLabel;

    public StatusBar() {
        setBackground(new Color(250, 250, 252));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 228)),
            BorderFactory.createEmptyBorder(6, 16, 6, 16)
        ));
        setLayout(new BorderLayout());

        // Lado izquierdo — punto verde + texto
        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        izquierda.setOpaque(false);

        JLabel dot = new JLabel("●");
        dot.setForeground(new Color(34, 197, 94)); // verde
        dot.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel estado = new JLabel("Sistema funcionando correctamente");
        estado.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        estado.setForeground(new Color(80, 80, 100));

        izquierda.add(dot);
        izquierda.add(estado);

        // Lado derecho — reloj
        relojLabel = new JLabel();
        relojLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        relojLabel.setForeground(new Color(100, 100, 120));
        actualizarReloj();

        add(izquierda,  BorderLayout.WEST);
        add(relojLabel, BorderLayout.EAST);

        // Actualiza el reloj cada 1 segundo
        new Timer(1000, e -> actualizarReloj()).start();
    }

    private void actualizarReloj() {
        String hora = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm"));
        relojLabel.setText("🕒 " + hora);
    }
}
