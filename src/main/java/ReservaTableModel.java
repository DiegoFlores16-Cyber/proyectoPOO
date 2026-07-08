import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ReservaTableModel extends AbstractTableModel {

    private final String[] COLUMNAS = {
        "ID", "FECHA", "HORA", "CANCHA", "TIPO", "PRECIO", "ESTADO"
    };

    private List<ReservasDeCanchas> reservas;
    private List<ReservasDeCanchas> reservasFiltradas;

    public ReservaTableModel(List<ReservasDeCanchas> reservas) {
        this.reservas          = new ArrayList<>(reservas);
        this.reservasFiltradas = new ArrayList<>(reservas);
    }

    @Override
    public int getRowCount() {
        return reservasFiltradas.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNAS.length;
    }

    @Override
    public String getColumnName(int col) {
        return COLUMNAS[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        ReservasDeCanchas r = reservasFiltradas.get(row);
        switch (col) {
            case 0: return r.getId();
            case 1: return r.getFecha();
            case 2: return r.getHora();
            case 3: return r.getCancha();
            case 4: return r.getTipo();
            case 5: return "$" + (int) r.getPrecio();
            case 6: return r.getEstado().name();
            default: return "";
        }
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false; // ninguna celda es editable
    }

    // Filtra las filas según el texto buscado
    public void filtrar(String texto, String estado) {
    reservasFiltradas.clear();
    String q = texto.trim().toLowerCase();

    for (ReservasDeCanchas r : reservas) {
        boolean coincideTexto = q.isEmpty()
            || r.getFecha().toLowerCase().contains(q)
            || r.getCancha().toLowerCase().contains(q)
            || r.getTipo().toLowerCase().contains(q);

        boolean coincideEstado = estado.equals("TODOS")
            || r.getEstado().name().equals(estado);

        if (coincideTexto && coincideEstado) {
            reservasFiltradas.add(r);
        }
    }
    fireTableDataChanged();
}

    // Agrega una reserva nueva
    public void agregarReserva(ReservasDeCanchas r) {
        reservas.add(r);
        filtrar("", "TODOS"); // muestra todo
    }

    // Totales para las tarjetas
    public int getTotalReservas() {
        return reservas.size();
    }

    public double getIngresosTotales() {
        double total = 0;
        for (ReservasDeCanchas r : reservas) {
            total += r.getPrecio();
        }
        return total;
    }
    // Elimina la reserva de una fila
    public void eliminarReserva(int fila) {
        ReservasDeCanchas r = reservasFiltradas.get(fila);
        reservas.remove(r);
        reservasFiltradas.remove(fila);
        fireTableDataChanged();
    }

// Devuelve la reserva de una fila
    public ReservasDeCanchas getReservaAt(int fila) {
        return reservasFiltradas.get(fila);
    }
    
    public List<ReservasDeCanchas> getTodasLasReservas() {
    return reservas;
    }
}
    