/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloV;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        
       
       Vuelo vueloIda = new Vuelo("Solo a", "Madrid", 5);

      
        vueloIda.agregarAsiento(new Asiento("1A", "Ejecutiva"));
        vueloIda.agregarAsiento(new Asiento("1B", "Ejecutiva"));
        vueloIda.agregarAsiento(new Asiento("12A", "Económica"));
        vueloIda.agregarAsiento(new Asiento("12B", "Económica"));
        vueloIda.agregarAsiento(new Asiento("12C", "Económica"));

     
        Pasajero p1 = new Pasajero("Kevin Alvear", "A1234567");
        Pasajero p2 = new Pasajero("María López", "B9876543");

       

        vueloIda.mostrarAsientosDisponibles();

       
        vueloIda.reservarAsiento("12A", p1);

 
        vueloIda.reservarAsiento("12A", p2);

     
        vueloIda.reservarAsiento("99X", p2);

        
        vueloIda.reservarAsiento("1A", p2);

        
        vueloIda.mostrarAsientosDisponibles();
    }
}
    

