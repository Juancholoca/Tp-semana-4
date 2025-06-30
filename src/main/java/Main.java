
import java.util.Scanner;

public class Main {
  
  static class Vehiculos {
    String marca;
    String modelo;
    int anio;
    
    public Vehiculos(String marca, String modelo, int anio) {
      this.marca = marca;
      this.modelo = modelo;
      this.anio = anio;
    }
    
    public void mostrarDetalles() {
      System.out.println("Marca: " + marca);
      System.out.println("Modelo: " + modelo);
      System.out.println("Año: " + anio);
    }
  }
  
  static class Auto extends Vehiculos {
    int numeroPuertas;
    
    public Auto(String marca, String modelo, int anio, int numeroPuertas) {
      super(marca, modelo, anio);
      this.numeroPuertas = numeroPuertas;
    }
    
    public void mostrarDetalles() {
      super.mostrarDetalles();
      System.out.println("Numero de puertas: " + numeroPuertas);
    }
  }
  
  static class Moto extends Vehiculos {
    int tipoManubrio;
    
    public Moto(String marca, String modelo, int anio, int tipoManubrio) {
      super(marca, modelo, anio);
      this.tipoManubrio = tipoManubrio;
    }
    
    public void mostrarDetalles() {
      super.mostrarDetalles();
      System.out.println("Tipo de manubrio: " + tipoManubrio);
    }
  }
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    // Crear objetos de Auto y Moto
    Auto auto1 = new Auto("Toyota", "Corolla", 2022, 4);
    Auto auto2 = new Auto("Honda", "Civic", 2021, 2);
    
    Moto moto1 = new Moto("Yamaha", "R1", 2023, 1);
    Moto moto2 = new Moto("Kawasaki", "Ninja", 2022, 2);
    
    // Llamar a los métodos mostrarDetalles() para mostrar toda la información
    System.out.println("=== INFORMACIÓN DE AUTOS ===");
    System.out.println("\nAuto 1:");
    auto1.mostrarDetalles();
    
    System.out.println("\nAuto 2:");
    auto2.mostrarDetalles();
    
    System.out.println("\n=== INFORMACIÓN DE MOTOS ===");
    System.out.println("\nMoto 1:");
    moto1.mostrarDetalles();
    
    System.out.println("\nMoto 2:");
    moto2.mostrarDetalles();
    
    scanner.close();
  }
}
