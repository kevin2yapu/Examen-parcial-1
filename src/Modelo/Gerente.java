/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Gerente extends Empleado{
    
    public double bonoGerencial;

    public Gerente(double bonoGerencial, String id, String nombres, double salarioBase) {
        super(id, nombres, salarioBase);
        this.bonoGerencial = bonoGerencial;
    }

    public double getBonoGerencial() {
        return bonoGerencial;
    }

    public void setBonoGerencial(double bonoGerencial) {
        this.bonoGerencial = bonoGerencial;
    }
    
    public double calcularBase(){
        return super.getSalarioBase()+ this.bonoGerencial;
    }
         
    
}
