/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_vehiculos;

/**
 *
 * @author illia
 */
public class Moto extends Vehiculo {
    
    private String cilindrada;
    
    public Moto() {
    }
    
    public String getCilindrada() {
        return cilindrada;
    }
    
    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }
    
    @Override
    public String mostrarInfo() {
        return "MOTO - Marca: " + getMarca() + 
               ", Color: " + getColor() + 
               ", Cilindrada: " + cilindrada;
    }
}