/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.secreto;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Secreto {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        char[] codigo = {' ', 'D', 'W', 'E', 'L', 'H', 'O', 'R'};
        
        String mensaje = "";
        
        System.out.println("Ingrese 10 numeroes entre el 1 y 7 para descubrir el mensaje: ");
        
        int contador = 0;
        while(contador < 10){
            System.out.println("Numero: " + (contador + 1) + ":");
            int num = sc.nextInt();
            
            if(num >= 1 && num <= 7){
                mensaje += codigo[num];
                contador++;
            }else{
                System.out.println("Numero invalido");
            }
        }
        
        System.out.println("El mensaje es: " + mensaje);
    }
}
