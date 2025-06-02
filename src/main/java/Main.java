
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Ingrese el nombre del producto: ");
    String nombre = scanner.nextLine();
    
    double precio = 0;
    // Leer precios usando while hasta que se ingrese un precio válido
    while (precio <= 0) {
      System.out.println("Ingrese el precio del producto (debe ser mayor a 0): ");
      precio = scanner.nextDouble();
      if (precio <= 0) {
        System.out.println("El precio debe ser mayor a 0. Intente nuevamente.");
      }
    }
    
    System.out.println("Ingrese la cantidad de productos: ");
    int cantidad = scanner.nextInt();
    
    double total = precio * cantidad;
    System.out.println("El total de la compra es: " + total);
    
    final double IVA = 0.21;
    double totalConIVA = total + (total * IVA);
    System.out.println("El total de la compra con IVA es: " + totalConIVA);
    System.out.println("Ticket de compra" + "\n" + "Producto: " + nombre + "\n" + "Precio: " + precio + "\n" + "Cantidad: " + cantidad + "\n" + "Total: " + total);
    
    scanner.close();
  }
}
