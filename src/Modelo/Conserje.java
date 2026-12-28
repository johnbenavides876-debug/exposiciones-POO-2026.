/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author JOHN
 */
public class Conserje extends Empleado {
    private double sueldoBase;
    private int horasExtra; 
    private double valorHorasExtra;
    
    public Conserje(String nombre, String cedula, double sueldoBase, int horasExtra, double valorHorasExtra) {
        super(nombre, cedula);
        this.sueldoBase = sueldoBase;
        this.horasExtra = horasExtra;
        this.valorHorasExtra = valorHorasExtra;
}

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    public double getValorHoraExtra() {
        return valorHorasExtra;
    }

    public void setValorHoraExtra(double valorHoraExtra) {
        this.valorHorasExtra = valorHoraExtra;
    }
    
    @Override
    public double calcularSalario() {
        return sueldoBase + (horasExtra * valorHorasExtra);
    }
    @Override 
    public String getCargo(){
        return "Conserje";
    }
}