/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
public class Operativo extends Personal {
    private String ubicacion; // "campo" o "papeleria"
    private Empleado empleado;
    
    
    public Operativo(String nombre, int edad, int numeroHijos, double sueldoBase, String ubicacion) {
        super(nombre, edad, numeroHijos, sueldoBase);
        this.ubicacion = ubicacion;
    }
    
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    
  
    public Empleado getEmpleado() {
        return empleado;
    }
    
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    
    
    @Override
    public double calcularSueldo() {
        double sueldo = getSueldoBase();
        
        // Bonificación por ubicación
        if (ubicacion.equalsIgnoreCase("campo")) {
            sueldo += 10; 
        } else if (ubicacion.equalsIgnoreCase("papeleria")) {
            sueldo += 5; 
        }
        
        
        sueldo += calcularBonificacionHijos();
        
        
        if (getEdad() < 15) {
            sueldo -= 100;
        }
        
        return sueldo;
    }
    
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: Operativo");
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Sueldo a recibir: " + calcularSueldo());
        if (empleado != null) {
            System.out.println("Empleado asociado: " + empleado.getTitulo());
        }
        System.out.println("---");
    }
}