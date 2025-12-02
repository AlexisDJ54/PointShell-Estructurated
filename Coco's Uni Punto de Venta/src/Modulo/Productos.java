package Modulo;

public class Productos{
    public int id;
    public String nombre;
    public String descripcion;
    public double presio;
    public int existencia;
    public int idProveedor;
    
    public Productos (int id, String nombre, String descripcion, double presio, int existencia, int idProveedor){
        this.id=id;
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.presio=presio;
        this.existencia=existencia;
        this.idProveedor=idProveedor;
    }
}
