/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
public class Administrativo extends Personal {
    private String jornada; 
    private Empleado empleado;
    
  
    public Administrativo(String nombre, int edad, int numeroHijos, double sueldoBase, String jornada) {
        super(nombre, edad, numeroHijos, sueldoBase);
        this.jornada = jornada;
    }
    
    
    public String getJornada() {
        return jornada;
    }
    
    public void setJornada(String jornada) {
        this.jornada = jornada;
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
        
        
        if (jornada.equalsIgnoreCase("vespertina")) {
            sueldo += 50; // bonificación por jornada vespertina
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
        System.out.println("Tipo: Administrativo");
        System.out.println("Jornada: " + jornada);
        System.out.println("Sueldo a recibir: " + calcularSueldo());
        if (empleado != null) {
            System.out.println("Empleado asociado: " + empleado.getTitulo());
        }
        System.out.println("---");
    }
}
 