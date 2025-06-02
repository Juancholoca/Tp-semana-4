
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> productos = new ArrayList<>();

    System.out.print("¿Cuántos productos va a ingresar? ");
    int cantidadProductos = scanner.nextInt();
    scanner.nextLine(); // Consumir el salto de línea

    // Usar for para leer los nombres de los productos
    for(int i = 0; i < cantidadProductos; i++){
        System.out.print("Ingrese el nombre del producto " + (i + 1) + ": ");
        String nombreProducto = scanner.nextLine();
        productos.add(nombreProducto);
    }

    // Mostrar la lista completa al final
    System.out.println("\n=== LISTA DE COMPRAS ===");
    for(int i = 0; i < productos.size(); i++){
        System.out.println((i + 1) + ". " + productos.get(i));
    }
    
    scanner.close();
  }
}
