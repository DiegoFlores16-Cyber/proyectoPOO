import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;

public class EstadoBadgeRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        JLabel label = new JLabel(value != null ? value.toString() : "");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setOpaque(true);

        String estado = value != null ? value.toString().toUpperCase() : "";

        switch (estado) {
            case "CONFIRMADA":
                label.setForeground(new Color(21, 128, 61));   
                label.setBackground(new Color(220, 252, 231));
                break;
            case "PENDIENTE":
                label.setForeground(new Color(180, 120, 0));   
                label.setBackground(new Color(254, 243, 199)); 
                break;
            case "CANCELADA":
                label.setForeground(new Color(185, 28, 28));   
                label.setBackground(new Color(254, 226, 226)); 
                break;
            default:
                label.setForeground(Color.DARK_GRAY);
                label.setBackground(Color.LIGHT_GRAY);
        }

        if (isSelected) {
            label.setBackground(table.getSelectionBackground());
        }

        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(label.getForeground(), 1),
            BorderFactory.createEmptyBorder(2, 10, 2, 10)
        ));

        return label;
    }
}