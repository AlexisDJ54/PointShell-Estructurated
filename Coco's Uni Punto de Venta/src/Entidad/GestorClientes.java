package Entidad;
import Modulo.Clientes;
import Entidad.*;
import Modulo.Ventas;
public class GestorClientes{
GestorReporte gestorReporte;
private Clientes[] clientes;
 private int cantidad;
 private static final int MAX_CURSOS = 1000;
 
 public GestorClientes() {
 this.clientes = new Clientes[MAX_CURSOS];
 this.cantidad = 0;
 }
 
 // CREATE - Agregar nuevo curso
 public boolean agregarCliente(int id, String nombre, String direecion, String telefono, String email) {
 if (cantidad >= MAX_CURSOS) {
 System.out.println("Error: No hay espacio para más clientes");
 return false;
 }
 
 if (buscarClientePorID(id) != null) {
 System.out.println("Error: Ya existe un cliente con ID: " + id);
 return false;
 }
 
 clientes[cantidad] = new Clientes(id, nombre, direecion, telefono, email);
 cantidad++;
 System.out.println("Cliente agregado exitosamente");
 return true;
 }
 
 // READ - Buscar curso por código
 public Clientes buscarClientePorID(int id) {
 for (int i = 0; i < cantidad; i++) {
 if (clientes[i].id == id) {
 return clientes[i];
 }
 }
 return null;
 }
 
 // READ - Listar todos los clientes
 public void listarClientes() {
 if (cantidad == 0) {
 System.out.println("No hay Clientes registrados");
 return; 
 }
 System.out.println("\n=== LISTA DE CLIENTES ===");
 for (int i = 0; i < cantidad; i++) {
 Clientes c = clientes[i];
 System.out.printf("%d. ID: %d, Nombre: %s, Direccion: %s, Telefono: %s, Email: %s%n", 
 i + 1, c.id, c.nombre, c.direccion, c.telefono, c.email);
 }
}
 
 // UPDATE - Actualizar curso
 public boolean actualizarCliente(int id, String nombre, String direecion, String telefono, String email) {
 Clientes clientes = buscarClientePorID(id);
 if (clientes == null) {
 System.out.println("Error: No se encontró el cliente con el ID " + id);
 return false;
 }
 
 clientes.nombre = nombre;
 clientes.direccion = direecion;
 clientes.telefono = telefono;
 clientes.email = email;
 System.out.println("Cliente actualizado exitosamente");
 return true;
 }
 
// DELETE - Eliminar cliente
public boolean eliminarCliente(int id, GestorReporte gestorReporte) {
    Clientes cliente = buscarClientePorID(id);
    if (cliente == null) {
        System.out.println("Error: No se encontró el cliente con ID: " + id);
        return false;
    }
    
    // Verificar si el cliente tiene ventas asociadas
    if (tieneVentasAsociadas(id, gestorReporte)) {
        System.out.println("Error: No se puede eliminar el cliente con ID " + id + " porque tiene ventas asociadas");
        return false;
    }
    
    // Si no tiene ventas, proceder con la eliminación
    for (int i = 0; i < cantidad; i++) {
        if (clientes[i].id == id) {
            // Mover todos los elementos una posición hacia atrás
            for (int j = i; j < cantidad - 1; j++) {
                clientes[j] = clientes[j + 1];
            }
            clientes[cantidad - 1] = null;
            cantidad--;
            System.out.println("Cliente eliminado exitosamente");
            return true;
        }
    }
    
    return false;
}

// Método para verificar si un cliente tiene ventas asociadas
private boolean tieneVentasAsociadas(int idCliente, GestorReporte gestorReporte) {
    if (gestorReporte == null) {
        System.out.println("Error: Gestor de reportes no disponible");
        return false;
    }
    
    Ventas[] ventas = gestorReporte.getVentas();
    int contadorVentas = gestorReporte.getContador();
    
    for (int i = 0; i < contadorVentas; i++) {
        if (ventas[i].idCliente == idCliente) {
            return true;
        }
    }
    return false;
}
 
 public int getCantidad() {
 return cantidad;
 }
 
 public boolean existeCliente(int id) {
 return buscarClientePorID(id) != null;
 }
}