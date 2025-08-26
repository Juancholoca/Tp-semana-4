
import java.util.Scanner;

public class Main {
  
  static class Vehiculo {
    private String marca;
    private double velocidad;
    
    public Vehiculo(String marca, double velocidad) {
      this.marca = marca;
      this.velocidad = velocidad;
    }
    
    public String getMarca() {
      return marca;
    }
    
    public double getVelocidad() {
      return velocidad;
    }
    
    public void setMarca(String marca) {
      this.marca = marca;
    }
    
    public void setVelocidad(double velocidad) {
      this.velocidad = velocidad;
    }
    
    public void mostrarInfo() {
      System.out.println("Marca: " + marca);
      System.out.println("Velocidad: " + velocidad + " km/h");
    }
    

    @Override
    public String toString() {
      return "Vehiculo{marca='" + marca + "', velocidad=" + velocidad + " km/h}";
    }
    
    public void mover() {
      System.out.println("El vehículo se está moviendo");
    }
  }
  
  static class VehiculoDeportivo {
    private String marca;
    private double velocidad;
    private boolean turbo;
    
    public VehiculoDeportivo(String marca, double velocidad, boolean turbo) {
      this.marca = marca;
      this.velocidad = velocidad;
      this.turbo = turbo;
    }
    
    public String getMarca() {
      return marca;
    }
    
    public double getVelocidad() {
      return velocidad;
    }
    
    public boolean isTurbo() {
      return turbo;
    }
    
    public void setMarca(String marca) {
      this.marca = marca;
    }
    
    public void setVelocidad(double velocidad) {
      this.velocidad = velocidad;
    }
    
    public void setTurbo(boolean turbo) {
      this.turbo = turbo;
    }
    
    public void mostrarInfo() {
      System.out.println("Marca: " + marca);
      System.out.println("Velocidad: " + velocidad + " km/h");
      System.out.println("Turbo: " + (turbo ? "Activado" : "Desactivado"));
    }
    
    public void mover() {
      System.out.println("El vehículo deportivo acelera con turbo");
    }
  }
  
  public static void main(String[] args) {
    System.out.println("=== EJERCICIO 1 - POO BÁSICO ===\n");
    
    Vehiculo vehiculo1 = new Vehiculo("Toyota", 120.5);
    VehiculoDeportivo deportivo1 = new VehiculoDeportivo("Ferrari", 300.0, true);
    
    System.out.println("=== VEHÍCULO NORMAL ===");
    vehiculo1.mostrarInfo();
    System.out.println("toString(): " + vehiculo1.toString());
    vehiculo1.mover();
    
    System.out.println("\n=== VEHÍCULO DEPORTIVO ===");
    deportivo1.mostrarInfo();
    deportivo1.mover();
    
    System.out.println("\n=== MODIFICANDO ATRIBUTOS CON SETTERS ===");
    vehiculo1.setVelocidad(150.0);
    deportivo1.setTurbo(false);
    
    System.out.println("Vehículo después de cambio:");
    System.out.println("Velocidad: " + vehiculo1.getVelocidad() + " km/h");
    
    System.out.println("Vehículo deportivo después de cambio:");
    System.out.println("Turbo: " + (deportivo1.isTurbo() ? "Activado" : "Desactivado"));
  }
}
