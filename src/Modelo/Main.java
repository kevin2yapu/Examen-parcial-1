/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        Empleado[] listaNomina= new Empleado[21];

        listaNomina[0] = new Desarrollador("Java", "DEV-01", "Pedro Gómez", 2500.0);
       listaNomina[1] = new Desarrollador("Python", "DEV-02", "María López", 3000.0);
       listaNomina[2] = new Desarrollador("JavaScript", "DEV-03", "Juan Pérez", 2200.0);
       listaNomina[3] = new Desarrollador("Java", "DEV-04", "Ana Martínez", 2800.0);
       listaNomina[4] = new Desarrollador("C#", "DEV-05", "Luis Rodríguez", 2600.0);
       listaNomina[5] = new Desarrollador("Python", "DEV-06", "Carlos Sáenz", 2900.0);
       listaNomina[6] = new Desarrollador("Java", "DEV-07", "Elena Rostova", 3100.0);
       listaNomina[7] = new Desarrollador("JavaScript", "DEV-08", "Diego Torres", 2400.0);
       listaNomina[8] = new Desarrollador("Python", "DEV-09", "Laura Benítez", 2700.0);
       listaNomina[9] = new Desarrollador("Java", "DEV-10", "Sonia Vega", 3200.0);
       listaNomina[10] = new Desarrollador("HTML", "DEV-11", "Jorge Ruiz", 2300.0);
       listaNomina[11] = new Desarrollador("Python", "DEV-12", "Clara Mendieta", 2850.0);
       listaNomina[12] = new Desarrollador("Java", "DEV-13", "Andrés Castro", 2650.0);
       listaNomina[13] = new Desarrollador("C#", "DEV-14", "Sofía Peralta", 3300.0);
       listaNomina[14] = new Desarrollador("JavaScript", "DEV-15", "Ricardo Franco", 2100.0);
       listaNomina[15] = new Desarrollador("Python", "DEV-16", "Gabriela Soto", 2950.0);
       listaNomina[16] = new Desarrollador("Java", "DEV-17", "Manuel Palacios", 3400.0);
       listaNomina[17] = new Desarrollador("PHP", "DEV-18", "Lucía Méndez", 2250.0);
       listaNomina[18] = new Desarrollador("Python", "DEV-19", "Tomás Herrera", 2750.0);        
       listaNomina[19] = new Gerente(1200.0, "GER-01", "Carlos Mendoza", 4500.0);
       listaNomina[20] = new Gerente(1500.0, "GER-02", "Laura Sofía", 5000.0);
       
       for (Empleado emp : listaNomina) {
            // El ciclo for-each funciona perfectamente con arreglos tradicionales
            System.out.println("Empleado: " + emp.getNombres());
            System.out.println("ID:       " + emp.getId());
            System.out.println("Base:     $" + emp.getSalarioBase());
            System.out.println("Final:    $" + emp.calcularSalario());
       }
    }
}
