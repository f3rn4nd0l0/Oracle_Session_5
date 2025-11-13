/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.planetas;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Planetas {

    public static void main(String[] args) {
        
        int option = 0;
        double factor = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa tu peso: ");
        
        
        double peso = sc.nextDouble();
        
        
                while (option != 8){
            System.out.println("Selecciona un planeta donde quieras saber tu peso: ");
            System.out.println("Opcion 1: Mercurio");
            System.out.println("Opcion 2: Venus");
            System.out.println("Opcion 3: Marte");
            System.out.println("Opcion 4: Jupiter");
            System.out.println("Opcion 5: Saturno");
            System.out.println("Opcion 6: Urano");
            System.out.println("Opcion 7: Neptuno");
            System.out.println("Opcion 8: Salir");
            
            
            try{
                option = sc.nextInt();
            }catch(Exception e){
                System.out.println("Error!, no es valido");
                sc.nextLine();
            }
        switch(option){
            
            case 1: 
                factor = 0.38;
                break;
                
            case 2: 
                factor = 0.91;
                break;
                
            case 3: 
                factor = 0.38;
                break;
                
            case 4: 
                factor = 2.36;
                break;
                
            case 5: 
                factor = 0.92;
                break;
                
            case 6: 
                factor = 0.89;
                break;
                
            case 7: 
                factor = 1.13;
                break;
                
            case 8: 
                System.out.println("Adios");
                continue;
                
            default:
                System.out.println("Opcion no valida");
                continue;
            
        }
        
        double resultado = peso * factor;
                    System.out.println("Tu peso es de: " + resultado);
        
    }

    }

}
