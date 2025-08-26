
public class VehiculoDeportivo {
    private String marca;
    private double velocidad;
    private boolean turbo;
    
    // Constructor con parámetros
    public VehiculoDeportivo(String marca, double velocidad, boolean turbo) {
        this.marca = marca;
        this.velocidad = velocidad;
        this.turbo = turbo;
    }
    
    // Getters
    public String getMarca() {
        return marca;
    }
    
    public double getVelocidad() {
        return velocidad;
    }
    
    public boolean isTurbo() {
        return turbo;
    }
    
    // Setters
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
    
    public void setTurbo(boolean turbo) {
        this.turbo = turbo;
    }
    
    // Método mostrarInfo()
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad: " + velocidad + " km/h");
        System.out.println("Turbo: " + (turbo ? "Activado" : "Desactivado"));
    }
    
    // Método mover()
    public void mover() {
        System.out.println("El vehículo deportivo acelera con turbo");
    }
}
