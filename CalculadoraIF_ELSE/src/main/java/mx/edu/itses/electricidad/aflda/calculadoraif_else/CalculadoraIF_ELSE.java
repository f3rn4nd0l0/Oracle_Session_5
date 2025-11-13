/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.calculadoraif_else;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class CalculadoraIF_ELSE {

    public static void main(String[] args) {
        
        
        Scanner sc = new Scanner(System.in);
        
        double resultado;
        
        System.out.println("Ingresa el primer numero: ");
        double primer = sc.nextDouble();
        
        System.out.println("Ingresa el segundo numero: ");
        double segundo = sc.nextDouble();
        
        System.out.println("Ingresa el caracter que quieras utilizar: +, -, /, *, %: ");
        char signo = sc.next().charAt(0);
        
        if(signo == '+'){
            resultado = primer + segundo;
            System.out.println("El resultado es: " + resultado);
            
        }else if (signo == '-'){
            resultado = primer - segundo;
            System.out.println("El resultado es: " + resultado);
            
        }else if (signo == '/'){
            if(segundo != 0){
            resultado = primer / segundo;
            System.out.println("El resultado es: " + resultado);
            }else{
                System.out.println("No se puede dividir entre 0");
            }
            
        }else if (signo == '*'){
            resultado = primer * segundo;
            System.out.println("El resultado es: " + resultado);
            
        }else if (signo == '%'){
            if(segundo != 0){
            resultado = primer % segundo;
            System.out.println("El resultado es: " + resultado);
            }else{
                System.out.println("No se puede sacar modulo con 0");
            }
            
        }else{
            System.out.println("Operador no valida");
        }
          
        
        
    }
}
