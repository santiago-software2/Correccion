/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
public class Carro extends Vehiculo {
    private String placa;
    private int numeroPuertas;
    
    
    public Carro(String marca, String color, int año, String placa, int numeroPuertas) {
        super(marca, color, año);
        this.placa = placa;
        this.numeroPuertas = numeroPuertas;
    }
    
    
    public String getPlaca() {
        return placa;
    }
    
    public int getNumeroPuertas() {
        return numeroPuertas;
    }
    
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }
    
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Placa: " + placa + ", Puertas: " + numeroPuertas);
    }
}
