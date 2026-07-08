import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class ReservasPanel extends JPanel {

    private ReservaTableModel tableModel;
    private JTable tabla;

    public ReservasPanel(List<ReservasDeCanchas> reservas) {
        setBackground(new Color(245, 246, 250));
        setLayout(new BorderLayout(0, 0));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 0, 24));

        tableModel = new ReservaTableModel(reservas);
        tabla      = buildTabla();

        add(buildHeader(),     BorderLayout.NORTH);
        add(buildTablaPanel(), BorderLayout.CENTER);
        add(buildStatsPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));

        JLabel titulo = new JLabel("  Reservas Registradas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(new Color(30, 30, 60));
        header.add(titulo, BorderLayout.WEST);

        return header;
    }

    private JPanel buildTablaPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(buildSearchBar(),  BorderLayout.NORTH);
        panel.add(buildScrollPane(), BorderLayout.CENTER);
        panel.add(buildBotones(),    BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildSearchBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        bar.setOpaque(false);

        JTextField searchField = new JTextField(18);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 228)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JComboBox<String> estadoCombo = new JComboBox<>(new String[]{
            "TODOS", "CONFIRMADA", "PENDIENTE", "CANCELADA"
        });
        estadoCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnLimpiar.setBackground(Color.WHITE);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 228)),
            BorderFactory.createEmptyBorder(5, 14, 5, 14)
        ));

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { aplicarFiltro(); }
            public void removeUpdate(DocumentEvent e)  { aplicarFiltro(); }
            public void changedUpdate(DocumentEvent e) { aplicarFiltro(); }

            private void aplicarFiltro() {
                tableModel.filtrar(
                    searchField.getText(),
                    (String) estadoCombo.getSelectedItem()
                );
            }
        });

        estadoCombo.addActionListener(e -> tableModel.filtrar(
            searchField.getText(),
            (String) estadoCombo.getSelectedItem()
        ));

        btnLimpiar.addActionListener(e -> {
            searchField.setText("");
            estadoCombo.setSelectedIndex(0);
            tableModel.filtrar("", "TODOS");
        });

        bar.add(new JLabel("Buscar: "));
        bar.add(searchField);
        bar.add(new JLabel("Estado:"));
        bar.add(estadoCombo);
        bar.add(btnLimpiar);

        return bar;
    }

    private JScrollPane buildScrollPane() {
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 228)));
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    private JTable buildTabla() {
        JTable t = new JTable(tableModel);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(38);
        t.setGridColor(new Color(230, 232, 240));
        t.setShowVerticalLines(false);
        t.setFillsViewportHeight(true);
        t.setSelectionBackground(new Color(219, 234, 254));
        t.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = t.getTableHeader();
        header.setBackground(new Color(26, 82, 160));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setPreferredSize(new Dimension(0, 38));
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0
                        ? Color.WHITE
                        : new Color(248, 249, 253));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        };

        for (int i = 0; i < t.getColumnCount() - 1; i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        int[] anchos = {50, 100, 70, 130, 120, 90, 110};
        for (int i = 0; i < anchos.length; i++) {
            t.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        t.getColumnModel().getColumn(6).setCellRenderer(new EstadoBadgeRenderer());

        return t;
    }

    private JPanel buildBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panel.setOpaque(false);

        JButton btnVer = new JButton("Ver Reserva");
        btnVer.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnVer.setBackground(new Color(59, 130, 246));
        btnVer.setForeground(Color.WHITE);
        btnVer.setFocusPainted(false);
        btnVer.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnEliminar.setBackground(new Color(220, 38, 38));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));

        btnVer.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(null,
                    "Selecciona una reserva de la tabla.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            ReservasDeCanchas r = tableModel.getReservaAt(fila);
            JOptionPane.showMessageDialog(null,
                "ID:      " + r.getId()           + "\n" +
                "Fecha:   " + r.getFecha()         + "\n" +
                "Hora:    " + r.getHora()          + "\n" +
                "Cancha:  " + r.getCancha()        + "\n" +
                "Tipo:    " + r.getTipo()          + "\n" +
                "Precio:  $" + (int) r.getPrecio() + "\n" +
                "Estado:  " + r.getEstado().name(),
                "Detalle de Reserva",
                JOptionPane.INFORMATION_MESSAGE);
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(null,
                    "Selecciona una reserva para eliminar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(null,
                "¿Estas seguro de que queres eliminar esta reserva?",
                "Confirmar eliminacion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.eliminarReserva(fila);
            }
        });

        panel.add(btnVer);
        panel.add(btnEliminar);

        return panel;
    }

    private JPanel buildStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 12, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 0, 20, 0));

        panel.add(crearCard("Total Reservas",
            String.valueOf(tableModel.getTotalReservas()),
            new Color(59, 130, 246)));

        panel.add(crearCard("Canchas Activas", "4",
            new Color(34, 197, 94)));

        return panel;
    }

    private JPanel crearCard(String etiqueta, String valor, Color color) {
        JPanel card = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 228)));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 2));
        textos.setOpaque(false);

        JLabel numLabel = new JLabel(valor);
        numLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        numLabel.setForeground(new Color(30, 30, 50));

        JLabel etqLabel = new JLabel(etiqueta);
        etqLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        etqLabel.setForeground(new Color(130, 130, 150));

        textos.add(numLabel);
        textos.add(etqLabel);

        card.add(textos);

        return card;
    }

    public void agregarReserva(ReservasDeCanchas r) {
        tableModel.agregarReserva(r);
    }

    public List<ReservasDeCanchas> getReservas() {
        return tableModel.getTodasLasReservas();
    }
}