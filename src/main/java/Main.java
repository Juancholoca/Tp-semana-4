
public class Main {
  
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
