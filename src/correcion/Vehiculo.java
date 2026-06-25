/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
public class Vehiculo {
    private String marca;
    private String color;
    private int año;
    
    
    public Vehiculo(String marca, String color, int año) {
        this.marca = marca;
        this.color = color;
        this.año = año;
    }
    
    
    public String getMarca() {
        return marca;
    }
    
    public String getColor() {
        return color;
    }
    
    public int getAño() {
        return año;
    }
    
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    
    public void mostrarInfo() {
        System.out.println("Vehículo - Marca: " + marca + ", Color: " + color + ", Año: " + año);
    }
}
