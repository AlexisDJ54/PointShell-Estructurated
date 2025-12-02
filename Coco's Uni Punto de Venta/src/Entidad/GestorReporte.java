package Entidad;
import Entidad.*;
import Modulo.*;
import Modulo.Ventas;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class GestorReporte {
    private Ventas[] ventas;
    private int cantidad;
    private static final int MAX_VENTAS = 1000;
    private Scanner scanner;
    
    public GestorReporte() {
        this.ventas = new Ventas[MAX_VENTAS];
        this.cantidad = 0;
        this.scanner = new Scanner(System.in);
    }
    // Registrar venta (MODIFICADO para pedir fecha)
    public boolean realizarVenta(int id, int idCliente, int idProducto, int 
            cantidadVenta, GestorClientes gestorClientes, GestorProductos gestorProductos) {
        if(cantidad >= MAX_VENTAS) return false;
        if(existeVentas(id)){
            System.out.println("ID ya utilizado en una venta");
            return false;
        }
        if(!gestorClientes.existeCliente(idCliente)){
            System.out.println("El cliente no se ha encontrado");
            return false;
        }
        Productos productos = gestorProductos.buscarProductoPorCodigo(idProducto);
        if(productos == null){
            System.out.println("Producto no encontrado");
            return false;
        }
        
        if(productos.existencia < cantidadVenta){
            System.out.println("Stock insuficiente. Disponible: "+productos.existencia);
            return false;
        }
        // Pedir fecha
        Date fecha = pedirFecha();
        if (fecha == null) {
            System.out.println("Fecha inválida. Usando fecha actual.");
            fecha = new Date();
        }
        double tota = productos.presio * cantidadVenta;
        ventas[cantidad] = new Ventas(id, idCliente, idProducto, cantidadVenta, tota, fecha);
        cantidad++;
        gestorProductos.restarcantida(idProducto, cantidadVenta);
        System.out.println("Venta realizada. Total a pagar: $"+tota + " - Fecha: " + new 
        SimpleDateFormat("dd/MM/yyyy").format(fecha));
        return true;
    }
    
    private boolean existeVentas(int id){
        for(int i = 0; i < cantidad; i++) {
            if (ventas[i].idVenta == id) return true;
        }
        return false;
    }
    
    // Método para pedir fecha al usuario
    private Date pedirFecha() {
        try {
            System.out.println("Ingrese la fecha de la venta:");
            System.out.print("Día (1-31): ");
            int dia = scanner.nextInt();
            System.out.print("Mes (1-12): ");
            int mes = scanner.nextInt();
            System.out.print("Año (ej: 2024): ");
            int año = scanner.nextInt();
            scanner.nextLine();
            if (dia < 1 || dia > 31 || mes < 1 || mes > 12 || año < 1900) {
                System.out.println("Fecha inválida. Usando fecha actual.");
                return new Date();
            }
            @SuppressWarnings("deprecation")
            Date fecha = new Date(año - 1900, mes - 1, dia);
            return fecha;
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar buffer en caso de error
            return new Date();
        }
    }
    // Listar todas las ventas
    public void listarVentas() {
        if (cantidad == 0) {
            System.out.println("No hay ventas registradas");
            return; 
        }
        System.out.println("\n=== LISTA DE VENTAS ===");
        for (int i = 0; i < cantidad; i++) {
            Ventas v = ventas[i];
            System.out.printf("%d. ID Venta: %d, ID Cliente: %d, ID Producto: %d, "
                    + "Cantidad: %d, Total: $%.2f, Fecha: %s%n", 
                i + 1, v.idVenta, v.idCliente, v.idProducto, v.cantidad, v.total, v.getFechaFormateada());
        }
    }
   
    // Buscar ventas por día
    public void buscarVentasPorDia() {
        if (cantidad == 0) {
            System.out.println("No hay ventas registradas");
            return;
        }
        
        System.out.print("Ingrese el día a buscar (1-31): ");
        int diaBuscado = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\n=== VENTAS DEL DÍA " + diaBuscado + " ===");
        boolean encontradas = false;
        
        for (int i = 0; i < cantidad; i++) {
            Ventas v = ventas[i];
            if (v.getDia() == diaBuscado) {
                System.out.printf("ID Venta: %d, Cliente: %d, Producto: %d, "
                        + "Cantidad: %d, Total: $%.2f, Fecha: %s%n", 
                    v.idVenta, v.idCliente, v.idProducto, v.cantidad, v.total, v.getFechaFormateada());
                encontradas = true;
            }
        }
        
        if (!encontradas) {
            System.out.println("No se encontraron ventas para el día " + diaBuscado);
        }
    }
    
    // Buscar ventas por mes
    public void buscarVentasPorMes() {
        if (cantidad == 0) {
            System.out.println("No hay ventas registradas");
            return;
        }
        
        System.out.print("Ingrese el mes a buscar (1-12): ");
        int mesBuscado = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\n=== VENTAS DEL MES " + mesBuscado + " ===");
        boolean encontradas = false;
        
        for (int i = 0; i < cantidad; i++) {
            Ventas v = ventas[i];
            if (v.getMes() == mesBuscado) {
                System.out.printf("ID Venta: %d, Cliente: %d, Producto: %d, "
                        + "Cantidad: %d, Total: $%.2f, Fecha: %s%n", 
                    v.idVenta, v.idCliente, v.idProducto, v.cantidad, v.total, v.getFechaFormateada());
                encontradas = true;
            }
        }
        
        if (!encontradas) {
            System.out.println("No se encontraron ventas para el mes " + mesBuscado);
        }
    }
    
    // Buscar ventas por año
    public void buscarVentasPorAño() {
        if (cantidad == 0) {
            System.out.println("No hay ventas registradas");
            return;
        }
        
        System.out.print("Ingrese el año a buscar (ej: 2024): ");
        int añoBuscado = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("\n=== VENTAS DEL AÑO " + añoBuscado + " ===");
        boolean encontradas = false;
        
        for (int i = 0; i < cantidad; i++) {
            Ventas v = ventas[i];
            if (v.getAño() == añoBuscado) {
                System.out.printf("ID Venta: %d, Cliente: %d, Producto: %d, "
                        + "Cantidad: %d, Total: $%.2f, Fecha: %s%n", 
                    v.idVenta, v.idCliente, v.idProducto, v.cantidad, v.total, v.getFechaFormateada());
                encontradas = true;
            }
        }
        
        if (!encontradas) {
            System.out.println("No se encontraron ventas para el año " + añoBuscado);
        }
    }
    
    public Ventas[] getVentas(){ return ventas; }
    public int getContador(){ return cantidad; }
}