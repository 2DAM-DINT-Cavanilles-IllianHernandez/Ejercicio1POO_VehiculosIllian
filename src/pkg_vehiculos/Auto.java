/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_vehiculos;

/**
 *
 * @author illia
 */
// Auto hereda de Vehiculo
public class Auto extends Vehiculo {
    
    // Atributo propio de Auto
    private String tipoCombustible;
    
    public Auto() {
    }
    
    public String getTipoCombustible() {
        return tipoCombustible;
    }
    
    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }
    
    @Override
    public String mostrarInfo() {
        return "AUTO - Marca: " + getMarca() + 
               ", Color: " + getColor() + 
               ", Tipo combustible: " + tipoCombustible;
    }
}