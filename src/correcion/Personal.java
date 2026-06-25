/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
public class Personal {
    private String nombre;
    private int edad;
    private int numeroHijos;
    private double sueldoBase;
    
    
    public Personal(String nombre, int edad, int numeroHijos, double sueldoBase) {
        this.nombre = nombre;
        this.edad = edad;
        this.numeroHijos = numeroHijos;
        this.sueldoBase = sueldoBase;
    }
    
    
    public String getNombre() {
        return nombre;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public int getNumeroHijos() {
        return numeroHijos;
    }
    
    public double getSueldoBase() {
        return sueldoBase;
    }
    
    
    public double calcularBonificacionHijos() {
        return numeroHijos * 20;
    }
    
    
    public double calcularSueldo() {
        return sueldoBase + calcularBonificacionHijos();
    }
    
    
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Hijos: " + numeroHijos);
        System.out.println("Sueldo Base: " + sueldoBase);
    }
}