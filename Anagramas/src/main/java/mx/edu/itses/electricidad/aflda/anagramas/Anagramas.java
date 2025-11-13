/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.anagramas;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Anagramas {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingresa la primera cadena: ");
        String cadena1 = sc.nextLine();

        System.out.print("Ingrese la segunda cadena: ");
        String cadena2 = sc.nextLine();

        if (esAnagrama(cadena1, cadena2)) {
            System.out.println("Las cadenas son anagramas.");
        } else {
            System.out.println("Las cadenas NO son anagramas.");
        }
    }

    public static boolean esAnagrama(String s1, String s2) {
        s1 = s1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        s2 = s2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        if (s1.length() != s2.length()) {
            return false;
        }

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }
}
    

