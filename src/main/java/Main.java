// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Ingrese el nombre del producto: ");
      String nombre = scanner.nextLine();
      System.out.println("Ingrese el precio del producto: ");
      double precio = scanner.nextDouble();
      System.out.println("Ingrese la cantidad de productos: ");
      int cantidad = scanner.nextInt();
      double total = precio * cantidad;
      System.out.println("El total de la compra es: " + total);

    while(precio = 0){
      
         
      i++
    }

      final double IVA = 0.21;
      double totalConIVA = total + (total * IVA);
      System.out.println("El total de la compra con IVA es: " + totalConIVA);
      System.out.println("Ticket de compra" + "\n" + "Producto: " + nombre + "\n" + "Precio: " + precio + "\n" + "Cantidad: " + cantidad + "\n" + "Total: " + total);  
    }

  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}