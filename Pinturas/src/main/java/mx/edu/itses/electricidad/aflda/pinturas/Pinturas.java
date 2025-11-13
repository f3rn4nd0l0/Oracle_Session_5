/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.pinturas;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Pinturas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Escriba la altura de su habitación (en pies): ");
        double altura = sc.nextDouble();
        
        System.out.println("Escriba el ancho de su habitación(en pies): ");
        double ancho = sc.nextDouble();
        
        System.out.println("Escribe el largo de su habitación (en pies): ");
        double largo = sc.nextDouble();
        
        double paredes = 2 * altura * largo + 2 * altura * ancho;
        double techo = largo * ancho;
        double area = paredes + techo;
        
        System.out.println("Area total de la habitacion para pintar es de: " + area);
        
        double cobertura5L = 1500.0;
        double cobertura1L = 300.0;
        double costo5L = 15.0;
        double costo1L = 4.0;
        
        int botes5L = (int)(area/cobertura5L);
        double restante = area - (botes5L * cobertura5L);
        
        int botes1L = (int)Math.ceil(restante/cobertura1L);
        
        //Esto es por si no cabe una de 5 litros
        if(botes5L == 0 && botes1L == 0){
            botes1L = 1;
        }
        
        double costo = (botes5L * costo5L) + (botes1L * costo1L);
        
        System.out.println("Botes de 5L: " + botes5L);
        System.out.println("Botes de 1L: " + botes1L);
        System.out.println("Costo Total: " + costo);
        
        
        
    }
}
