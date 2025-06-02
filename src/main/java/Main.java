// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Ingrese la cantidad de productos: ");
    int cantidad = scanner.nextInt();
    
    for(int i = 0; i < cantidad; i++){
        System.out.println("Cuántos productos quiere llevar?: ");
        String cantidad = scanner.nextLine();
    }

    System.out.println("Ingrese el nombre del producto: ");
      String nombre = scanner.nextLine();

      System.out.println("Ingrese el precio del producto: ");
      String precio = scanner.nextLine();

    System.out.println("Lista de compra: ");
    System.out.println("Producto: " + nombre);
    System.out.println("Precio: " + precio);
    System.out.println("Cantidad: " + cantidad);
    System.out.println("Total: " + (precio * cantidad));
    

  }
}
