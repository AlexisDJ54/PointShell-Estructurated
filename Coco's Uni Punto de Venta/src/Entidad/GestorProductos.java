package Entidad;
import Entidad.*;
import Modulo.Productos;
import Modulo.Ventas;
public class GestorProductos{
private GestorProveedores gestorProveedores;
private Productos[] productos;
 private int cantidad;
 private static final int MAX_CURSOS = 1000;
 
 public GestorProductos() {
 this.productos = new Productos[MAX_CURSOS];
 this.cantidad = 0;
 }
 
 // CREATE - Agregar nuevo curso
 public boolean agregarProduco(int id, String nombre, String descripcion, double
         presio, int existencia, int idProveedor, GestorProveedores gestorProveedores) {
 if (cantidad >= MAX_CURSOS) {
 System.out.println("Error: No hay espacio para más productos");
 return false;
 }
 if (buscarProductoPorCodigo(id) != null) {
 System.out.println("Error: Ya existe un producto con código " + id);
 return false;
 }
 // VALIDAR QUE EL PROVEEDOR EXISTA
 if (!gestorProveedores.existeProveedor(idProveedor)) {
 System.out.println("Error: No existe un proveedor con ID " + idProveedor);
 return false;
 }
 productos[cantidad] = new Productos(id, nombre, descripcion, presio, existencia, idProveedor);
 cantidad++;
 System.out.println("Producto agregado exitosamente");
 return true;
}
 
 // READ - Buscar curso por código
 public Productos buscarProductoPorCodigo(int id) {
 for (int i = 0; i < cantidad; i++) {
 if (productos[i].id == id) {
 return productos[i];
 }
 }
 return null;
 }
 
 // READ - Listar todos los cursos
 public void listarProdutos() {
    if (cantidad == 0) {
        System.out.println("No hay productos registrados");
        return; 
    }
    System.out.println("\n=== LISTA DE PRODUCTOS ===");
    for (int i = 0; i < cantidad; i++) {
        Productos c = productos[i];
        System.out.printf("%d. ID: %d, Nombre: %s, Descripcion: %s, Precio: %.2f, Existencia: %d, IdProveedor: %d%n", 
            i + 1, c.id, c.nombre, c.descripcion, c.presio, c.existencia, c.idProveedor);
    }
}
 
 //RESTAR cantidad
public boolean restarcantida(int id, int cantidadARestar){
 Productos producto = buscarProductoPorCodigo(id);
 if (producto == null) {
 System.out.println("Error: No se encontró el producto con código " + id);
 return false;
 }
 if (producto.existencia < cantidadARestar) {
 System.out.println("Error: Stock insuficiente. Disponible: " + producto.existencia);
 return false;
 }
 producto.existencia -= cantidadARestar;
 System.out.println("Stock actualizado. Nueva existencia: " + producto.existencia);
 return true;
}
 
 // UPDATE - Actualizar curso
 public boolean actualizarProducto(int id, String nombre, String descripcion, 
         double presio, int existencia, int idProveedor) {
 Productos productos = buscarProductoPorCodigo(id);
 if (productos == null) {
 System.out.println("Error: No se el producto con código " + id);
 return false;
 }
 
 productos.nombre = nombre;
 productos.descripcion = descripcion;
 productos.presio = presio;
 productos.existencia = existencia;
 productos.idProveedor = idProveedor;
 System.out.println("Producto actualizado exitosamente");
 return true;
 }
 
 // DELETE - Eliminar curso
 // DELETE - Eliminar producto (CON VALIDACIÓN DE VENTAS)
public boolean eliminarProducto(int id, GestorReporte gestorReporte) {
    // Primero verificar si el producto existe
    Productos producto = buscarProductoPorCodigo(id);
    if (producto == null) {
        System.out.println("Error: No se encontró un producto con código " + id);
        return false;
    }
    
    // Verificar si el producto tiene ventas asociadas
    if (tieneVentasAsociadas(id, gestorReporte)) {
        System.out.println("Error: No se puede eliminar el producto con ID " + id + " porque tiene ventas asociadas");
        return false;
    }
    
    // Si no tiene ventas, proceder con la eliminación
    for (int i = 0; i < cantidad; i++) {
        if (productos[i].id == id) {
            // Mover todos los elementos una posición hacia atrás
            for (int j = i; j < cantidad - 1; j++) {
                productos[j] = productos[j + 1];
            }
            productos[cantidad - 1] = null;
            cantidad--;
            System.out.println("Producto eliminado exitosamente");
            return true;
        }
    }
    
    return false;
}

// Método para verificar si un producto tiene ventas asociadas
private boolean tieneVentasAsociadas(int idProducto, GestorReporte gestorReporte) {
 if (gestorReporte == null) {
 System.out.println("Error: Gestor de reportes no disponible");
 return false;
 }
 Ventas[] ventas = gestorReporte.getVentas();
 int contadorVentas = gestorReporte.getContador();
 for (int i = 0; i < contadorVentas; i++) {
 if (ventas[i].idProducto == idProducto) {
 return true; 
 }
 }
 return false; 
}
 
 // Método auxiliar para buscar producto por índice (necesario para la validación)
public Productos buscarProductoPorIndice(int indice) {
    if (indice >= 0 && indice < cantidad) {
        return productos[indice];
    }
    return null;
}
 
 public int getCantidad() {
 return cantidad;
 }
 
 public boolean existeProducto(int id) {
 return buscarProductoPorCodigo(id) != null;
 }
}