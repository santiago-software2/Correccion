/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package correcion;

/**
 *
 * @author SUPERTRONICA
 */
import java.util.ArrayList;
 
public class Main {
    public static void main(String[] args) {
        
        System.out.println("==== SISTEMA DE PERSONAL ====\n");
        
        
        Empleado emp1 = new Empleado("Contador", "Encargado de contabilidad");
        Empleado emp2 = new Empleado("Operario", "Encargado de campo");
        
        
        Administrativo admin1 = new Administrativo("Juan Pérez", 30, 2, 850, "vespertina");
        admin1.setEmpleado(emp1);
        
        Administrativo admin2 = new Administrativo("María García", 28, 1, 850, "matutina");
        admin2.setEmpleado(emp1);
        
        
        Operativo oper1 = new Operativo("Carlos López", 35, 3, 920, "campo");
        oper1.setEmpleado(emp2);
        
        Operativo oper2 = new Operativo("Ana Martínez", 32, 2, 920, "papeleria");
        oper2.setEmpleado(emp2);
        
        
        ArrayList<Personal> personal = new ArrayList<>();
        personal.add(admin1);
        personal.add(admin2);
        personal.add(oper1);
        personal.add(oper2);
        
        
        System.out.println("--- INFORMACIÓN DE PERSONAL ---");
        for (Personal p : personal) {
            if (p instanceof Administrativo) {
                ((Administrativo) p).mostrarInfo();
            } else if (p instanceof Operativo) {
                ((Operativo) p).mostrarInfo();
            }
        }
        
        
        System.out.println("\n--- INFORMACIÓN DE VEHÍCULOS ---");
        
        Carro carro1 = new Carro("Toyota", "Blanco", 2020, "ABC-1234", 4);
        Carro carro2 = new Carro("Honda", "Negro", 2022, "XYZ-5678", 2);
        
        
        ArrayList<Carro> carros = new ArrayList<>();
        carros.add(carro1);
        carros.add(carro2);
        
        
        for (Carro c : carros) {
            c.mostrarInfo();
            System.out.println();
        }
        
        
        System.out.println("--- VALIDACIONES ---");
        System.out.println("Total administrativos: " + contarAdministrativos(personal));
        System.out.println("Total operativos: " + contarOperativos(personal));
        System.out.println("Total vehículos: " + carros.size());
        System.out.println("Sueldo promedio del personal: " + calcularSueldoPromedio(personal));
    }
    
    
    public static int contarAdministrativos(ArrayList<Personal> personal) {
        int contador = 0;
        for (Personal p : personal) {
            if (p instanceof Administrativo) {
                contador++;
            }
        }
        return contador;
    }
    
    
    public static int contarOperativos(ArrayList<Personal> personal) {
        int contador = 0;
        for (Personal p : personal) {
            if (p instanceof Operativo) {
                contador++;
            }
        }
        return contador;
    }
    
    public static double calcularSueldoPromedio(ArrayList<Personal> personal) {
        double suma = 0;
        for (Personal p : personal) {
            suma += p.calcularSueldo();
        }
        return suma / personal.size();
    }
}
  
