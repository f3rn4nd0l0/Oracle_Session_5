/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.inventory;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Inventory {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        Product p1 = new Product();
        Product p2 = new Product();
        
        Product p3 = new Product("Lapiz", 10.0, 220, "PO3");
        Product p4 = new Product("Borrador", 7.0, 110, "PO4");
        Product p5 = new Product("Sacapuntas", 12.0, 100, "PO5");
        Product p6 = new Product("Tijeras", 30.0, 80, "PO6");
        
        
        p1.setNombreProducto("Libreta");
        p1.setPrecio(20.0);
        p1.setExistencias(300);
        p1.setElemento("P01");
        
        p2.setNombreProducto("Resistol");
        p2.setPrecio(14.0);
        p2.setExistencias(50);
        p2.setElemento("P02");
        
        p6.setActive(false);
        
        System.out.println("INVENTARIO DE PRODUCTOS");
        
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);
    }
}
