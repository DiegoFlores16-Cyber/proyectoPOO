import java.awt.*;
import javax.swing.*;

public class SidebarPanel extends JPanel {
    private JFrame owner; 
    private ReservasPanel reservasPanel;

    public SidebarPanel(JFrame owner, ReservasPanel reservasPanel) {
        this.owner        = owner;
        this.reservasPanel = reservasPanel;
        setBackground(new Color(26, 82, 160));
        setPreferredSize(new Dimension(220, 0));
        setLayout(new BorderLayout());

        add(buildLogoPanel(), BorderLayout.NORTH);
        add(buildMenuPanel(), BorderLayout.CENTER);
    }

    private JPanel buildLogoPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(26, 82, 160));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        JLabel icono = new JLabel("⚽", SwingConstants.CENTER);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        icono.setForeground(Color.WHITE);
        icono.setAlignmentX(CENTER_ALIGNMENT);
        icono.setMaximumSize(new Dimension(220, 80));
        panel.add(icono);
        panel.add(Box.createVerticalStrut(10));

        for (String linea : new String[]{"SISTEMA DE", "RESERVAS DE", "CANCHAS"}) {
            JLabel lbl = new JLabel(linea, SwingConstants.CENTER);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(Color.WHITE);
            lbl.setAlignmentX(CENTER_ALIGNMENT);
            panel.add(lbl);
        }
        return panel;
    }

    private JPanel buildMenuPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(26, 82, 160));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        String[] opciones = {"Nueva Reserva", "Mostrar Reservas",
                             "Convertir F5 -> F7", "Generar Reporte", "Salir"};

        for (String opcion : opciones) {
            JButton btn = new JButton(opcion);
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(26, 82, 160));
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setMaximumSize(new Dimension(220, 44));
            btn.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 10));

            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    btn.setBackground(new Color(21, 67, 130));
                }
                
                public void mouseExited(java.awt.event.MouseEvent e) {
                    btn.setBackground(new Color(26, 82, 160));
                    
                }
            });
               btn.addActionListener(e -> {
            if (opcion.equals("Nueva Reserva")) {
                NuevaReservaDialog dialog = new NuevaReservaDialog(owner);
                dialog.setVisible(true);
                dialog.getReservaCreada().ifPresent(r -> {
                    reservasPanel.agregarReserva(r);
                });} else if (opcion.equals("Salir")) {
                int confirm = JOptionPane.showConfirmDialog(
                    owner,
                    "¿Estás seguro de que querés salir?",
                    "Salir",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            } else if (opcion.contains("Generar Reporte")) {    // ← agregá
                ReporteDialog reporte = new ReporteDialog(
                    owner, reservasPanel.getReservas());
                reporte.setVisible(true);
            } else if (opcion.contains("Convertir")) {          // ← agregá
                ConvertirCanchaDialog dialog = new ConvertirCanchaDialog(
                    owner, reservasPanel.getReservas());
                dialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(
                    owner,
                    "Función próximamente disponible.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
               
            panel.add(btn);
            panel.add(Box.createVerticalStrut(4));
        }
        return panel;
    }

    private JPanel buildUserPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 12));
        panel.setBackground(new Color(17, 55, 110));

        JLabel avatar = new JLabel("👤");
        avatar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));

        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setOpaque(false);

        JLabel nombre = new JLabel("Administrador");
        nombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        nombre.setForeground(Color.WHITE);

        JLabel email = new JLabel("admin@canchas.com");
        email.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        email.setForeground(new Color(180, 200, 230));

        info.add(nombre);
        info.add(email);
        panel.add(avatar);
        panel.add(info);
        return panel;
    }
}