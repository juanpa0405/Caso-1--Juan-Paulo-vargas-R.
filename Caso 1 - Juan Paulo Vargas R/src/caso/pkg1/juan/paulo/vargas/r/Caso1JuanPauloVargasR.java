/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso.pkg1.juan.paulo.vargas.r;

import javax.swing.JOptionPane;

/**
 *
 * @author juamp
 */
public class Caso1JuanPauloVargasR {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String nombre = JOptionPane.showInputDialog("Digite el nombre:");
        String apellido = JOptionPane.showInputDialog("Digite el apellido:");
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite el salario individual:"));
        double sem = salario * 0.0925; 
        double ivm = salario * 0.0508;  
        double totalCCSS = sem + ivm;

        double impuesto = 0.0;
        if (salario < 922000) {
            impuesto = 0.0;
        } else if (salario <= 1352000) {
            impuesto = (salario - 922000) * 0.10;
        } else if (salario <= 2373000) {
            impuesto = (salario - 1352000) * 0.15;
        } else {
            impuesto = (salario - 2373000) * 0.20;
        }

        double asociacion = salario * 0.025;

        double total = totalCCSS + impuesto + asociacion;
      
        double salarioNeto = salario - total;
      
        JOptionPane.showMessageDialog(null,"Empleado: " + nombre + " " + apellido);
        JOptionPane.showMessageDialog(null,"En consecuencia, la empresa deberá pagar a la CCSS un total de ₡"+ totalCCSS + ".");
        JOptionPane.showMessageDialog(null," La empresa deberá abonar a la CCSS el monto de ₡" +  totalCCSS + " por concepto de SEM e IVM");
        JOptionPane.showMessageDialog(null," La empresa deberá abonar al gobierno un monton de: ₡" +  impuesto+ "por concepto impuesto al salario");
        JOptionPane.showMessageDialog(null,"Para la asociación de la empresa se le asigna un valor de:"+ asociacion);
        JOptionPane.showMessageDialog(null," El salario del empleado es de:"+ salarioNeto);
                
     }
}