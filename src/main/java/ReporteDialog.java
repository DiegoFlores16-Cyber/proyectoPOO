import java.awt.*;
import java.util.List;
import javax.swing.*;

public class ReporteDialog extends JDialog {

    public ReporteDialog(JFrame owner, List<ReservasDeCanchas> reservas) {
        super(owner, "Reporte de Reservas", true);
        setSize(500, 500);
        setLocationRelativeTo(owner);
        setResizable(false);

        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        add(buildHeader(),          BorderLayout.NORTH);
        add(buildReporte(reservas), BorderLayout.CENTER);
        add(buildBotones(),         BorderLayout.SOUTH);
    }

    // ── Header ────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        header.setBackground(new Color(26, 82, 160));

        JLabel titulo = new JLabel("Reporte de Reservas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        header.add(titulo);

        return header;
    }

    // ── Contenido del reporte ─────────────────────────
    private JScrollPane buildReporte(List<ReservasDeCanchas> reservas) {

        // Calcular estadísticas
        int total       = reservas.size();
        int confirmadas = 0;
        int pendientes  = 0;
        int canceladas  = 0;
        double ingresos = 0;

        for (ReservasDeCanchas r : reservas) {
            ingresos += r.getPrecio();
            switch (r.getEstado()) {
                case CONFIRMADA: confirmadas++; break;
                case PENDIENTE:  pendientes++;  break;
                case CANCELADA:  canceladas++;  break;
            }
        }

        // Construir el texto del reporte
        StringBuilder sb = new StringBuilder();
        sb.append("=====================================\n");
        sb.append("     REPORTE DE RESERVAS DE CANCHAS  \n");
        sb.append("=====================================\n\n");

        sb.append("RESUMEN GENERAL\n");
        sb.append("-------------------------------------\n");
        sb.append("Total de reservas:    ").append(total).append("\n");
        sb.append("Confirmadas:          ").append(confirmadas).append("\n");
        sb.append("Pendientes:           ").append(pendientes).append("\n");
        sb.append("Canceladas:           ").append(canceladas).append("\n");
        sb.append("Ingresos totales:     $").append((int) ingresos).append("\n\n");

        sb.append("DETALLE DE RESERVAS\n");
        sb.append("-------------------------------------\n");

        for (ReservasDeCanchas r : reservas) {
            sb.append("ID: ").append(r.getId())
              .append(" | ").append(r.getFecha())
              .append(" ").append(r.getHora())
              .append(" | ").append(r.getCancha())
              .append(" | ").append(r.getTipo())
              .append(" | $").append((int) r.getPrecio())
              .append(" | ").append(r.getEstado().name())
              .append("\n");
        }

        sb.append("\n=====================================\n");

        // Mostrar en un JTextArea
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setEditable(false);
        textArea.setBackground(new Color(248, 249, 253));
        textArea.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        return scroll;
    }

    // ── Botones ───────────────────────────────────────
    private JPanel buildBotones() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        bar.setBackground(new Color(248, 249, 253));
        bar.setBorder(BorderFactory.createMatteBorder(
            1, 0, 0, 0, new Color(220, 220, 228)));

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCerrar.setBackground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 228)),
            BorderFactory.createEmptyBorder(7, 18, 7, 18)));
        btnCerrar.addActionListener(e -> dispose());

        JButton btnExportar = new JButton("Copiar al portapapeles");
        btnExportar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnExportar.setBackground(new Color(26, 82, 160));
        btnExportar.setForeground(Color.WHITE);
        btnExportar.setFocusPainted(false);
        btnExportar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(26, 82, 160)),
            BorderFactory.createEmptyBorder(7, 18, 7, 18)));
        btnExportar.addActionListener(e -> {
            java.awt.datatransfer.StringSelection sel =
                new java.awt.datatransfer.StringSelection(
                    ((JTextArea)((JScrollPane)((BorderLayout)getContentPane()
                    .getLayout()).getLayoutComponent(BorderLayout.CENTER))
                    .getViewport().getView()).getText()
                );
            java.awt.Toolkit.getDefaultToolkit()
                .getSystemClipboard().setContents(sel, null);
            JOptionPane.showMessageDialog(this,
                "Reporte copiado al portapapeles.",
                "Listo", JOptionPane.INFORMATION_MESSAGE);
        });

        bar.add(btnCerrar);
        bar.add(btnExportar);

        return bar;
    }
}