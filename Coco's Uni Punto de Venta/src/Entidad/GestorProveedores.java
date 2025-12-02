package Entidad;
import Modulo.Productos;
import Modulo.Proveedores;
public class GestorProveedores{
private Proveedores[] proveedores;
 private int cantidad;
 private static final int MAX_CURSOS = 1000;
 
 public GestorProveedores() {
 this.proveedores = new Proveedores[MAX_CURSOS];
 this.cantidad = 0;
 }
 
 // CREATE - Agregar nuevo curso
 public boolean agregarProveedor(int id, String nombre,String direccion,String telefono,String email) {
 if (cantidad >= MAX_CURSOS) {
 System.out.println("Error: No hay espacio para más proveedores");
 return false;
 }
 
 if (buscarProveedorPorCodigo(id) != null) {
 System.out.println("Error: Ya existe un proveedor con código " + id);
 return false;
 }
 
 proveedores[cantidad] = new Proveedores(id, nombre, direccion, telefono, email);
 cantidad++;
 System.out.println("Proveedor agregado exitosamente");
 return true;
 }
 
 // READ - Buscar curso por código
 public Proveedores buscarProveedorPorCodigo(int id) {
 for (int i = 0; i < cantidad; i++) {
 if (proveedores[i].id == id) {
 return proveedores[i];
 }
 }
 return null;
 }
 
 // READ - Listar todos los cursos
 public void listarProveedores() {
 if (cantidad == 0) {
 System.out.println("No hay proveedores registrados");
 return; 
 }
 System.out.println("\n=== LISTA DE PROVEEDORES ===");
 for (int i = 0; i < cantidad; i++) {
 Proveedores c = proveedores[i];
 System.out.printf("%d. ID: %d, Nombre: %s, Direccion: %s, Telefono: %s, Email: %s%n", 
 i + 1, c.id, c.nombre, c.direcion, c.telefono, c.email);
 }
}
 
 // UPDATE - Actualizar curso
 public boolean actualizarProveedor(int id, String nombre,String direccion,String telefono,String email) {
 Proveedores proveedores = buscarProveedorPorCodigo(id);
 if (proveedores == null) {
 System.out.println("Error: No se encontro el proveedor con ID " + id);
 return false;
 }
 
 proveedores.nombre = nombre;
 proveedores.direcion = direccion;
 proveedores.telefono = telefono;
 proveedores.email = email;
 System.out.println("Producto actualizado exitosamente");
 return true;
 }
 
 // DELETE - Eliminar Proveedor
public boolean eliminarProveedor(int id, GestorProductos gestorProductos) {
 Proveedores proveedor = buscarProveedorPorCodigo(id);
 if (proveedor == null) {
 System.out.println("Error: No se encontró un proveedor con código " + id);
 return false;
 }
 if (tieneProductosAsociados(id, gestorProductos)) {
 System.out.println("Error: No se puede eliminar el proveedor con ID " + id + " porque tiene productos asociados");
 return false;
    }

 for (int i = 0; i < cantidad; i++) {
 if (proveedores[i].id == id) {
 // Mover todos los elementos una posición hacia atrás
 for (int j = i; j < cantidad - 1; j++) {
 proveedores[j] = proveedores[j + 1];
 }
 proveedores[cantidad - 1] = null;
 cantidad--;
 System.out.println("Proveedor eliminado exitosamente");
 return true;
 }
 }
 return false;
}

// Verificar si un proveedor tiene productos
private boolean tieneProductosAsociados(int idProveedor, GestorProductos gestorProductos) {
 if (gestorProductos == null) {
 System.out.println("Error: Gestor de productos no disponible");
 return false;
 }
 for (int i = 0; i < gestorProductos.getCantidad(); i++) {
 Productos producto = gestorProductos.buscarProductoPorIndice(i);
 if (producto != null && producto.idProveedor == idProveedor) {
 return true;
 }
 }
 return false;
}
 
 public int getCantidad() {
 return cantidad;
 }
 
 public boolean existeProveedor(int id) {
 return buscarProveedorPorCodigo(id) != null;
 }
}