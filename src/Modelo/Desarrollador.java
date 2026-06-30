/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author KEVIN
 */
public class Desarrollador extends Empleado{
    
    public String lenguaPrincipal;

    public Desarrollador(String lenguaPrincipal, String id, String nombres, double salarioBase) {
        super(id, nombres, salarioBase);
        this.lenguaPrincipal = lenguaPrincipal;
    }

    public String getLenguaPrincipal() {
        return lenguaPrincipal;
    }

    public void setLenguaPrincipal(String lenguaPrincipal) {
        this.lenguaPrincipal = lenguaPrincipal;
    }
    
    
    @Override
    public double calcularSalario(){
        double salario= super.getSalarioBase();
        if(lenguaPrincipal.equalsIgnoreCase("Python")){
            return salario * 1.10;
        }
        else if (lenguaPrincipal.equalsIgnoreCase("Java")){
            return salario * 1.15;
            
        }
        return salario;
    }
    
}
