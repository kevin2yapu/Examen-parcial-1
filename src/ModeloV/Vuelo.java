/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloV;

/**
 *
 * @author KEVIN
 */
public class Vuelo {
   
    private String numeroVuelo;
    private String destino;
    private int contadorAsientos;   
    
     private Asiento[] listaAsientos; 
   
    public Vuelo(String numeroVuelo, String destino, int capacidad) {
        this.numeroVuelo = numeroVuelo;
        this.destino = destino;
        this.listaAsientos = new Asiento[capacidad]; 
        this.contadorAsientos = 0; 
    }

   
    public void agregarAsiento(Asiento asiento) {
        if (contadorAsientos < listaAsientos.length) {
            this.listaAsientos[contadorAsientos] = asiento;
            contadorAsientos++; 
        } else {
            System.out.println(" No se pueden agregar más asientos. Avión lleno.");
        }
    }

   
    public void mostrarAsientosDisponibles() {
        System.out.println(" ASIENTOS DISPONIBLES PARA EL VUELO " + numeroVuelo + " A " + destino );
        boolean hayDisponibles = false;
        
     
        for (Asiento asiento : listaAsientos) {
            if (asiento != null && !asiento.isEstaOcupado()) {
                System.out.println("Asiento: " + asiento.getNumeroAsiento() + " Clase: " + asiento.getClase());
                hayDisponibles = true;
            }
        }
        
        if (hayDisponibles) {
            System.out.println(" No hay asientos disponibles en este vuelo.");
        }
        System.out.println(); 
    }

    
    public void reservarAsiento(String numeroAsiento, Pasajero pasajero) {
        Asiento asientoEncontrado = null;

        for (Asiento asiento : listaAsientos) {
            if (asiento != null && asiento.getNumeroAsiento().equalsIgnoreCase(numeroAsiento)) {
                asientoEncontrado = asiento;
                break;
            }
        }

        if (asientoEncontrado == null) {
            System.out.println(" El asiento \"" + numeroAsiento + "\" no existe en este vuelo.");
        } else {
           
            boolean exito = asientoEncontrado.ocuparAsiento();
            
            if (exito) {
                System.out.println(" RESERVA CONFIRMADA");
                System.out.println("Pasajero: " + pasajero.getNombres() + " (Pasaporte: " + pasajero.getPasaporte() + ")");
                System.out.println("Asiento:  " + asientoEncontrado.getNumeroAsiento() + " [" + asientoEncontrado.getClase() + "]");
            } else {
                System.out.println(" El asiento \"" + numeroAsiento + "\" ya se encuentra ocupado.");
            }
        }
        System.out.println(); 
    }
}
    

