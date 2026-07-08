/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/**
 *
 * @author diego
 */
public class ReservasDeCanchas {

    public enum Estado { CONFIRMADA, PENDIENTE, CANCELADA }

    private int    id;
    private String fecha;
    private String hora;
    private String cancha;
    private String tipo;
    private double precio;
    private Estado estado;

    public ReservasDeCanchas(int id, String fecha, String hora,
                              String cancha, String tipo, double precio, Estado estado) {
        this.id     = id;
        this.fecha  = fecha;
        this.hora   = hora;
        this.cancha = cancha;
        this.tipo   = tipo;
        this.precio = precio;
        this.estado = estado;
    }                             
    // Getters 
    public int    getId()     { return id; }
    public String getFecha()  { return fecha; }
    public String getHora()   { return hora; }
    public String getCancha() { return cancha; }
    public String getTipo()   { return tipo; }
    public double getPrecio() { return precio; }
    public Estado getEstado() { return estado; }
    public void setCancha(String cancha) { this.cancha = cancha; }
    public void setPrecio(double precio) { this.precio = precio; }

}                               
