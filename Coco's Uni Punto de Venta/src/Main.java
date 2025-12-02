import Entidad.*;
import Modulo.Productos;
import Modulo.Proveedores;
import Modulo.Clientes;
import Modulo.Ventas;
import java.util.Date;
import java.util.Scanner;
public class Main {
 private GestorClientes gestorClientes;
 private GestorProductos gestorProductos;
 private GestorProveedores gestorProveedores;
 private GestorReporte gestorReporte;
 private java.util.Scanner scanner;
 
 public Main() {
    this.gestorClientes = new GestorClientes();
    this.gestorProductos = new GestorProductos();
    this.gestorProveedores = new GestorProveedores();
    this.gestorReporte = new GestorReporte();
    this.scanner = new java.util.Scanner(System.in);
}
 
 public void mostrarMenuPrincipal() {
 while (true) {
 System.out.println("\n=== PUNTO DE VENTA COCO ===");
 System.out.println("1. Gestión de Productos");
 System.out.println("2. Gestión de Proveedores");
 System.out.println("3. Gestión de Clientes");
 System.out.println("4. Gestión de Ventas");
 System.out.println("5. Salir");
 System.out.print("Seleccione una opción: ");
 
 int opcion = leerEntero();
 
 switch (opcion) {
 case 1:
 menuGestionProductos();
 break;
 case 2:
 menuGestionProveedores();
 break;
 case 3:
 menuGestionClientes();
 break;
 case 4:
 menuGestionVentas();
 break;
 case 5:
 System.out.println("¡Hasta pronto!");
 return;
 default:
 System.out.println("Opción no válida");
 }
 }
 }
 
 private void menuGestionProductos() {
 while (true) {
 System.out.println("\n=== GESTIÓN DE ALUMNOS ===");
 System.out.println("1. Agregar producto");
 System.out.println("2. Listar productos");
 System.out.println("3. Buscar producto por ID");
 System.out.println("4. Actualizar producto");
 System.out.println("5. Eliminar producto");
 System.out.println("6. Volver al menú principal");
 System.out.print("Seleccione una opción: ");
 
 int opcion = leerEntero();
 
 switch (opcion) {
 case 1:
 agregarProductos();
 break;
 case 2:
 gestorProductos.listarProdutos();
 break;
 case 3:
 buscarProducto();
 break;
 case 4:
 actualizarProducto();
 break;
 case 5:
 eliminarProducto();
 break;
 case 6:
 return;
 default:
 System.out.println("Opción no válida");
 }
 }
 }
 
 private void menuGestionProveedores() {
 while (true) {
 System.out.println("\n=== GESTIÓN DE PROVEEDORES ===");
 System.out.println("1. Agregar Proveedor");
 System.out.println("2. Listar Proveedor");
 System.out.println("3. Buscar proveedor por código");
 System.out.println("4. Actualizar proveedor");
 System.out.println("5. Eliminar proveedor");
 System.out.println("6. Volver al menú principal");
 System.out.print("Seleccione una opción: ");
 
 int opcion = leerEntero();
 
 switch (opcion) {
 case 1:
 agregarProveedor();
 break;
 case 2:
 gestorProveedores.listarProveedores();
 break;
 case 3:
 buscarProveedor();
 break;
 case 4:
 actualizarProveedor();
 break;
 case 5:
 eliminarProveedor();
 break;
 case 6:
 return;
 default:
 System.out.println("Opción no válida");
 }
 }
 }
 
 private void menuGestionClientes() {
 while (true) {
 System.out.println("\n=== GESTIÓN DE CLIENTES ===");
 System.out.println("1. Agregar Cliente");
 System.out.println("2. Listar Clientes");
 System.out.println("3. Buscar cliente por código");
 System.out.println("4. Actualizar cliente");
 System.out.println("5. Eliminar cliente");
 System.out.println("6. Volver al menú principal");
 System.out.print("Seleccione una opción: ");
 
 int opcion = leerEntero();
 
 switch (opcion) {
 case 1:
 agregarCliente();
 break;
 case 2:
 gestorClientes.listarClientes();
 break;
 case 3:
 buscarCliente();
 break;
 case 4:
 actualizarCliente();
 break;
 case 5:
 eliminarCliente();
 break;
 case 6:
 return;
 default:
 System.out.println("Opción no válida");
 }
 }
 }
 
 private void menuGestionVentas() {
 while (true) {
 System.out.println("\n=== GESTIÓN DE VENTAS ===");
 System.out.println("1. Realizar Venta");
 System.out.println("2. Listar Todas las Ventas");
 System.out.println("3. Buscar Ventas por Día");
 System.out.println("4. Buscar Ventas por Mes");
 System.out.println("5. Buscar Ventas por Año");
 System.out.println("6. Volver al menú principal");
 System.out.print("Seleccione una opción: ");
        
 int opcion = leerEntero();
        
 switch (opcion) {
 case 1:
 agregarVenta();
 break;
 case 2:
 gestorReporte.listarVentas();
 break;
 case 3:
 gestorReporte.buscarVentasPorDia();
 break;
 case 4:
 gestorReporte.buscarVentasPorMes();
 break;
 case 5:
 gestorReporte.buscarVentasPorAño();
 break;
 case 6:
 return;
 default:
 System.out.println("Opción no válida");
 }
 }
}
 
 // Métodos auxiliares para las operaciones
private void agregarProductos() {
 System.out.print("ID del producto: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Descripcion: ");
 String des = scanner.nextLine();
 System.out.print("Precio: ");
 double presio = scanner.nextDouble();
 System.out.println("Existencia:");
 int existencia = scanner.nextInt();
 System.out.println("IdProveedor:");
 int idpro = scanner.nextInt();
 scanner.nextLine();
 gestorProductos.agregarProduco(id, nombre, des, presio, existencia, idpro, gestorProveedores
 );
}
 
 private void buscarProducto() {
 System.out.print("ID del producto a buscar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 Productos productos = gestorProductos.buscarProductoPorCodigo(id);
 if (productos != null) {
 System.out.println("Producto encontrado:");
 System.out.printf("ID: %d, Nombre: %s, Descripcion: %s, Precio: %.2f, Existencia: %d, IdProveedor: %d%n", 
 productos.id, productos.nombre, productos.descripcion, productos.presio, 
 productos.existencia, productos.idProveedor);
 } else {
 System.out.println("Producto no encontrado");
 }
}
 
 private void actualizarProducto() {
 System.out.print("ID del producto a actualizar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Descripcion: ");
 String des = scanner.nextLine();
 System.out.print("Precio: ");
 double presio = scanner.nextDouble();
 scanner.nextLine();
 System.out.println("Existencia:");
 int existencia = scanner.nextInt();
 scanner.nextLine();
 System.out.println("IdProveedor:");
 int idpro = scanner.nextInt();
 scanner.nextLine();
 gestorProductos.actualizarProducto(id, nombre, des, presio, existencia, idpro);
}
 
 private void eliminarProducto() {
 System.out.print("ID del producto a eliminar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 gestorProductos.eliminarProducto(id, gestorReporte);
 }
 
 private void agregarProveedor() {
 System.out.print("Código del proveedor: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Dirección: ");
 String direccion = scanner.nextLine();
 System.out.print("Teléfono: ");
 String telefono = scanner.nextLine();
 System.out.println("Email:");
 String email = scanner.nextLine();
 gestorProveedores.agregarProveedor(id, nombre, direccion, telefono, email);
}
 
 private void buscarProveedor() {
 System.out.print("Código del proveedor a buscar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 Proveedores proveedores = gestorProveedores.buscarProveedorPorCodigo(id);
 if (proveedores != null) {
 System.out.println("Proveedor encontrado:");
 System.out.printf("ID: %d, Nombre: %s, Direccion: %s, Telefono: %s, Email: %s%n", 
 proveedores.id, proveedores.nombre, proveedores.direcion, proveedores.telefono, proveedores.email);
 } else {
 System.out.println("Proveedor no encontrado");
 }
}
 
 private void actualizarProveedor() {
 System.out.print("Código del proveedor: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Direccion: ");
 String descripcion = scanner.nextLine();
 System.out.print("Telefono: ");
 String telefono = scanner.nextLine();
 System.out.println("Email");
 String email = scanner.nextLine();
 
 gestorProveedores.actualizarProveedor(id, nombre, descripcion, telefono,email);
 }
 
 private void eliminarProveedor() {
 System.out.print("Código del curso a eliminar: ");
 int id = scanner.nextInt();
 gestorProveedores.eliminarProveedor(id, gestorProductos);
 }
 
 private void agregarCliente() {
 System.out.print("ID del Cliente: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Direccion: ");
 String direccion = scanner.nextLine();
 System.out.print("Telefono: ");
 String telefono = scanner.nextLine();
 System.out.println("Email:");
 String email = scanner.nextLine();
 gestorClientes.agregarCliente(id, nombre, direccion, telefono, email);
}
 
 private void buscarCliente() {
 System.out.print("ID del cliente a buscar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 Clientes clientes = gestorClientes.buscarClientePorID(id);
 if (clientes != null) {
 System.out.println("Cliente encontrado:");
 System.out.printf("ID: %d, Nombre: %s, Direccion: %s, Telefono: %s, Email: %s%n", 
 clientes.id, clientes.nombre, clientes.direccion, clientes.telefono, clientes.email);
 } else {
 System.out.println("Cliente no encontrado");
 }
}
 
 private void actualizarCliente() {
 System.out.print("ID del Cliente: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 System.out.print("Nombre: ");
 String nombre = scanner.nextLine();
 System.out.print("Direccion: ");
 String direccion = scanner.nextLine();
 System.out.print("Telefono: ");
 String telefono = scanner.nextLine();
 System.out.println("Email:");
 String email = scanner.nextLine();
 gestorClientes.actualizarCliente(id, nombre, direccion, telefono, email); // Cambié a actualizarCliente
}
 
 private void eliminarCliente() {
 System.out.print("ID del cliente a eliminar: ");
 int id = scanner.nextInt();
 scanner.nextLine();
 gestorClientes.eliminarCliente(id, gestorReporte);
}
 
 private void agregarVenta() {
 System.out.println("ID de la venta:");
 int idven = scanner.nextInt();
 System.out.print("ID del cliente: ");
 int idcli = scanner.nextInt();
 System.out.print("ID del producto: ");
 int idpro = scanner.nextInt();
 System.out.println("Cantidad del producto:");
 int cantidadv = scanner.nextInt();
 scanner.nextLine();
 boolean exito = gestorReporte.realizarVenta(idven, idcli, idpro, cantidadv, gestorClientes, gestorProductos);
 if(exito) {
 System.out.println("Venta registrada exitosamente");
 } else {
 System.out.println("Error al registrar la venta");
 }
}
 private int leerEntero() {
 while (true) {
 try {
 int valor = Integer.parseInt(scanner.nextLine());
 return valor;
 } catch (NumberFormatException e) {
 System.out.print("Por favor, ingrese un número válido: ");
 }
 }
 }
}