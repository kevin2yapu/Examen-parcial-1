/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloV;

/**
 *
 * @author KEVIN
 */
public class Asiento {
    private String numeroAsiento;
    private String clase; 
    private boolean estaOcupado;

    public Asiento(String numeroAsiento, String clase) {
        this.numeroAsiento = numeroAsiento;
        this.clase = clase;
        this.estaOcupado = false;
    }

    public String getNumeroAsiento() {
        return numeroAsiento; 
        
    }
    
    public String getClase() {
        return clase; 
    
    }
    
    public boolean isEstaOcupado() { 
        return estaOcupado;
    
    }

   
    public boolean ocuparAsiento() {
        if (this.estaOcupado) {
            return false; 
        }
        this.estaOcupado = true;
        return true;
    }

    public void liberarAsiento() {
        this.estaOcupado = false;
    }
}

    
    

