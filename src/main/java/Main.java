// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    double totalCompra = 0;
    int numeroProducto = 1;
    
    System.out.println("=== SISTEMA DE CAJERO ===");
    System.out.println("Ingrese el precio de cada producto (0 para terminar)");
    
    double precio = -1; // Inicializar con valor diferente a 0
    
    while (precio != 0) {
      System.out.print("Precio del producto " + numeroProducto + ": $");
      precio = scanner.nextDouble();
      
      if (precio > 0) {
        totalCompra += precio;
        System.out.println("Producto agregado. Subtotal: $" + totalCompra);
        numeroProducto++;
      } else if (precio < 0) {
        System.out.println("Error: El precio no puede ser negativo. Intente nuevamente.");
      }
    }
    
    if (totalCompra > 0) {
      System.out.println("\n=== RESUMEN DE COMPRA ===");
      System.out.println("Total de productos: " + (numeroProducto - 1));
      System.out.println("Subtotal: $" + totalCompra);
      
      final double IVA = 0.21;
      double totalConIVA = totalCompra + (totalCompra * IVA);
      System.out.println("IVA (21%): $" + (totalCompra * IVA));
      System.out.println("TOTAL A PAGAR: $" + totalConIVA);
    } else {
      System.out.println("No se registraron productos.");
    }
    
    scanner.close();
  }
}
