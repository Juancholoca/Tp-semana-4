
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int suma = 0;
    int numero;
    
    while(true){
      System.out.println("Ingrese un numero: ");
      numero = scanner.nextInt();
      
      if(numero < 0){
        break;
      }
      
      suma = suma + numero;
    }
    
    System.out.println("La suma de los numeros ingresados es: " + suma);
    System.out.println("Numero negativo ingresado, saliendo del programa...");
    
    scanner.close();
  }
}
