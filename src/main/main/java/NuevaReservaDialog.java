import java.awt.*;
import java.util.Optional;
import javax.swing.*;

public class NuevaReservaDialog extends JDialog {

    private ReservasDeCanchas reservaCreada = null;

    // Campos del formulario
    private JTextField fechaField;
    private JTextField horaField;
    private JComboBox<String> canchaCombo;
    private JComboBox<String> tipoCombo;
    private JComboBox<String> estadoCombo;

    public NuevaReservaDialog(JFrame owner) {
        super(owner, "Nueva Reserva", true);
        setSize(420, 370);
        setLocationRelativeTo(owner);
        setResizable(false);

        getContentPane().setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        add(buildHeader(),    BorderLayout.NORTH);
        add(buildFormPanel(), BorderLayout.CENTER);
        add(buildBotones(),   BorderLayout.SOUTH);
    }

    // ── Header azul ───────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        header.setBackground(new Color(26, 82, 160));

        JLabel titulo = new JLabel("Nueva Reserva");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        header.add(titulo);

        return header;
    }

    // ── Formulario ────────────────────────────────────
    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(20, 24, 10, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill   = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 4, 6, 4);

        fechaField  = new JTextField("10/06/2025");
        horaField   = new JTextField("20:00");
        canchaCombo = new JComboBox<>(new String[]{
            "Cancha 1 (F5)", "Cancha 2 (F5)",
            "Cancha 3 (F7)", "Cancha 4 (F5)"
        });
        tipoCombo   = new JComboBox<>(new String[]{
            "Partido", "Entrenamiento", "Torneo"
        });
        estadoCombo = new JComboBox<>(new String[]{
            "CONFIRMADA", "PENDIENTE", "CANCELADA"
        });

        agregarFila(form, gbc, 0, "Fecha (dd/mm/aaaa):", fechaField);
        agregarFila(form, gbc, 1, "Hora (HH:mm):",       horaField);
        agregarFila(form, gbc, 2, "Cancha:",              canchaCombo);
        agregarFila(form, gbc, 3, "Tipo:",                tipoCombo);
        agregarFila(form, gbc, 4, "Estado:",              estadoCombo);

        return form;
    }

    private void agregarFila(JPanel form, GridBagConstraints gbc,
                              int fila, String labelText, JComponent campo) {
        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0.4;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(60, 60, 90));
        form.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 0.6;
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        form.add(campo, gbc);
    }

    // ── Botones ───────────────────────────────────────
    private JPanel buildBotones() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        bar.setBackground(new Color(248, 249, 253));
        bar.setBorder(BorderFactory.createMatteBorder(
            1, 0, 0, 0, new Color(220, 220, 228)));

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());

        JButton btnGuardar = new JButton("Guardar Reserva");
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGuardar.setBackground(new Color(26, 82, 160));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(e -> guardar());

        bar.add(btnCancelar);
        bar.add(btnGuardar);

        return bar;
    }

    // ── Lógica de guardado ────────────────────────────
    private static int contadorId = 6; // empieza desde 6 porque ya hay 5 datos

    private void guardar() {
        String fecha = fechaField.getText().trim();
        String hora  = horaField.getText().trim();

        // Validar que no estén vacíos
        if (fecha.isEmpty() || hora.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Fecha y hora son obligatorias.",
                "Campos requeridos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        String cancha     = (String) canchaCombo.getSelectedItem();
        String tipo       = (String) tipoCombo.getSelectedItem();
        String estadoTexto = (String) estadoCombo.getSelectedItem();

        // Precio según tipo de cancha
        double precio = cancha.contains("F7") ? 15000 : 10000;

        ReservasDeCanchas.Estado estado =
            ReservasDeCanchas.Estado.valueOf(estadoTexto);

        reservaCreada = new ReservasDeCanchas(
            contadorId++, fecha, hora, cancha, tipo, precio, estado);

        dispose(); // cierra el diálogo
    }

    // Devuelve la reserva creada
    public Optional<ReservasDeCanchas> getReservaCreada() {
        return Optional.ofNullable(reservaCreada);
    }
}