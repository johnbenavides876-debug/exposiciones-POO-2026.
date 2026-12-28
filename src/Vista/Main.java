/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.Conserje;
import Modelo.Docente;
import Modelo.Rector;
import Modelo.Empleado;

public class Main {
    public static void main (String[]args){
        Empleado docente = new Docente("Ana Pérez", "1001", 80, 12.5);
        Empleado rector = new Rector ("luis Torrez", "1002", 1800, 400);
        Empleado conserje = new Conserje("Carlos Mora", "1003", 600, 10, 4);
        
        System.out.println("NOMINA DE PAGOS");
        System.out.println(docente.getCargo()+"/"+ docente.getNombre()+ "/$"+docente.calcularSalario());
        System.out.println(rector.getCargo() + " / " + rector.getNombre() + " / $" + rector.calcularSalario());
        System.out.println(conserje.getCargo() + " / " + conserje.getNombre() + " / $" + conserje.calcularSalario());
        
        double total = docente.calcularSalario() + rector.calcularSalario() + conserje.calcularSalario();
        System.out.println("TOTAL NOMINA: $ "+ total );
    }
}
