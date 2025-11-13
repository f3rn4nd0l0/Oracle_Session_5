/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.examenfinal;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class ExamenFinal {

    public static void main(String[] args) {

/*6.  Un profesor de universidad eximirá a un estudiante de hacer el examen final si se cumple alguno de estos criterios: 
• Tiene una media igual o superior al 90 % en clase y ha faltado a un número de clases igual o inferior a 3. 
• Tiene una media igual o superior al 80 % en clase y no ha faltado a ninguna clase. 
• El programa a continuación determinará si el estudiante queda o no exento de hacer el examen.  
• Vuelva a escribir el programa utilizando solo una sentencia if.*/ 
 
 double average; 
 int daysAbsent; 
 boolean exempt=false; 
  
 Scanner reader= new Scanner(System.in); 
 System.out.println("Please answer the following questions."); 
  
 System.out.println("What is your average in the class?"); 
 average=reader.nextDouble(); 
  
 System.out.println("How class lectures have you missed?"); 
 daysAbsent=reader.nextInt(); 
  
 if((average>=90 && daysAbsent <= 3) || (average>=80 && daysAbsent == 0)){
     exempt = true;
 }
  
 if(exempt) 
  System.out.println("Congratulations!  You are exempt from the final exam."); 
 else 
  System.out.println("You are not exempt from the final exam."); 
   
  }//end of main 
  
}//end of class 

