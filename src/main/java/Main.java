
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    class Vehiculos{
      String marca;
      String modelo;
      int anio;
      public Vehiculos(String marca, String modelo, int anio){
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
      }
      public void mostrarDetalles(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
      }
      class auto extends Vehiculos{
        int numeroPuertas;
        public auto(String marca, String modelo, int anio, int numeroPuertas){
          super(marca, modelo, anio);
          this.numeroPuertas = numeroPuertas;
        }
        public void mostrarDetalles(){
          super.mostrarDetalles();
          System.out.println("Numero de puertas: " + numeroPuertas);
        }
      class moto extends Vehiculos{
        int tipoManubrio;
        public moto(String marca, String modelo, int anio, int tipoManubrio){
          super(marca, modelo, anio);
          this.tipoManubrio = tipoManubrio;
        }
        public void mostrarDetalles(){
          super.mostrarDetalles();
          System.out.println("Tipo de manubrio: " + tipoManubrio);
        }
      }
    }
    }
  }
}



