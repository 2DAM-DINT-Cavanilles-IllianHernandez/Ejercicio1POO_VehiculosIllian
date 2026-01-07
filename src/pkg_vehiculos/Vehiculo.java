/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_vehiculos;

/**
 *
 * @author illia
 */
public class Vehiculo {
    
    // Atributos privados (encapsulamiento)
    private String marca;
    private String color;
    
    // Constructor vacío (por simplicidad)
    public Vehiculo() {
    }
    
    // Getters y setters
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    // Método que devolverá la información del vehículo
    public String mostrarInfo() {
        return "Vehículo marca " + marca + ", color " + color;
    }
}
