import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class ConvertirCanchaDialog extends JDialog {

    private List<ReservasDeCanchas> reservas;
    private JTable tabla;
    private List<ReservasDeCanchas> reservasF5;

    public ConvertirCanchaDialog(JFrame owner, List<ReservasDeCanchas> reservas) {
        super(owner, "Convertir Cancha F5 -> F7", true);
        this.reservas = reservas;
        setSize(500, 400);
        setLocationRelativeTo(owner);
        setResizable(false);

        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildTabla(),   BorderLayout.CENTER);
        add(buildBotones(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        header.setBackground(new Color(26, 82, 160));

        JLabel titulo = new JLabel("Convertir Cancha F5 -> F7");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("  Selecciona una reserva F5 para convertir");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitulo.setForeground(new Color(180, 200, 230));

        header.add(titulo);
        header.add(subtitulo);

        return header;
    }

    private JScrollPane buildTabla() {
        String[] columnas = {"ID", "FECHA", "HORA", "CANCHA", "TIPO", "PRECIO"};

        reservasF5 = new ArrayList<>();
        for (ReservasDeCanchas r : reservas) {
            if (r.getCancha().contains("F5")) {
                reservasF5.add(r);
            }
        }

        Object[][] datos = new Object[reservasF5.size()][6];
        for (int i = 0; i < reservasF5.size(); i++) {
            ReservasDeCanchas r = reservasF5.get(i);
            datos[i][0] = r.getId();
            datos[i][1] = r.getFecha();
            datos[i][2] = r.getHora();
            datos[i][3] = r.getCancha();
            datos[i][4] = r.getTipo();
            datos[i][5] = "$" + (int) r.getPrecio();
        }

        tabla = new JTable(datos, columnas) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(35);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setBackground(new Color(26, 82, 160));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        return scroll;
    }

    private JPanel buildBotones() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        bar.setBackground(new Color(248, 249, 253));
        bar.setBorder(BorderFactory.createMatteBorder(
            1, 0, 0, 0, new Color(220, 220, 228)));

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 228)),
            BorderFactory.createEmptyBorder(7, 18, 7, 18)));
        btnCancelar.addActionListener(e -> dispose());

        JButton btnConvertir = new JButton("Convertir a F7");
        btnConvertir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnConvertir.setBackground(new Color(26, 82, 160));
        btnConvertir.setForeground(Color.WHITE);
        btnConvertir.setFocusPainted(false);
        btnConvertir.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(26, 82, 160)),
            BorderFactory.createEmptyBorder(7, 18, 7, 18)));

        btnConvertir.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this,
                    "Selecciona una reserva para convertir.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            ReservasDeCanchas r = reservasF5.get(fila);
            String canchaActual = r.getCancha();
            String nuevaCancha  = canchaActual.replace("F5", "F7");
            r.setCancha(nuevaCancha);
            r.setPrecio(15000);

            JOptionPane.showMessageDialog(this,
                "Reserva ID " + r.getId() + " convertida a " +
                nuevaCancha + " exitosamente.",
                "Conversion exitosa",
                JOptionPane.INFORMATION_MESSAGE);

            dispose();
        });

        bar.add(btnCancelar);
        bar.add(btnConvertir);

        return bar;
    }
}