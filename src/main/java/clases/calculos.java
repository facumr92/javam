package clases;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author facundorubil
 */
public class calculos {
    
   public float numero1;
   public float numero2;

   
   public float sumar(String num1, String num2){
    numero1=  Integer.parseInt(num1);
    numero2=  Integer.parseInt(num2);
    return numero1+numero2;
  
}
   
   public float restar(String num1, String num2){
    numero1=  Integer.parseInt(num1);
    numero2=  Integer.parseInt(num2);
    return numero1-numero2;
  
}
   public float multiplicar(String num1, String num2){
    numero1=  Integer.parseInt(num1);
    numero2=  Integer.parseInt(num2);
    return numero1*numero2;
  
}
   public float dividir(String num1, String num2){
    numero1=  Integer.parseInt(num1);
    numero2=  Integer.parseInt(num2);
    
    return numero1/numero2;
  
}
   public void limpiar(){
       
    }
}
