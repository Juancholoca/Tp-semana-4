// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Ingrese un numero: ");
    int numero = scanner.nextInt();
    int suma = 0;
    while(numero >= 0){
      System.out.println("Ingrese un numero: ");
      numero = scanner.nextInt();
      suma = suma + numero;
      
    }
      System.out.println("La suma de los numeros ingresados es: " + suma);
      System.out.println("Numero negativo ingresado, saliendo del programa...");

  }
}

    

  

