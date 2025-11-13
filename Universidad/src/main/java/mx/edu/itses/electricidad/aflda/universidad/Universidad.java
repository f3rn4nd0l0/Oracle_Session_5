/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.universidad;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Universidad {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la cantidad de alumnos que hay en tu instituto: ");
        int alumnos = sc.nextInt();
        
        System.out.println("Introduce tu nota media (GPA): ");
        double gpa = sc.nextDouble();
        
        System.out.println("Introduce tu puntuación SAT: ");
        double sat = sc.nextDouble();
        
        System.out.println("¿Eres el primer o segundo estudiate con l calificación más alta? (true / false)");
        boolean mejor = sc.nextBoolean();
        
        boolean cumplir = true;
        
        if(mejor && alumnos >= 1400){
            cumplir = true;
        }else if(gpa >= 4.0 && sat >= 1100){
            cumplir = true;
            
        }else if(gpa >= 3.5 && sat >= 1300){
            cumplir = true;
            
        }else if(gpa >= 3.0 && sat >= 1500){
            cumplir = true;
        }
        
        if(cumplir){
            System.out.println("Felicidades. Puedes entrar a la universidad");
        }else{
            System.out.println("No cumples con los requisitos para entrar a la universidad");
        }
        
    }
}
