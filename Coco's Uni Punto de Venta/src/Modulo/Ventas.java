package Modulo;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Ventas {
    public int idVenta;
    public int idCliente;
    public int idProducto;
    public int cantidad;
    public double total;
    public Date fecha;
    
    public Ventas(int id, int idCliente, int idProducto, int cantidad, double total, Date fecha){
        this.idVenta = id;
        this.idCliente = idCliente;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.total = total;
        this.fecha = fecha;
    }
    
    // Métodos para obtener componentes de la fecha
    public int getDia() {
        return fecha.getDate();
    }
    
    public int getMes() {
        return fecha.getMonth() + 1; // +1 porque enero es 0
    }
    
    public int getAño() {
        return fecha.getYear() + 1900; // +1900 porque cuenta desde 1900
    }
    
    public String getFechaFormateada() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(fecha);
    }
}