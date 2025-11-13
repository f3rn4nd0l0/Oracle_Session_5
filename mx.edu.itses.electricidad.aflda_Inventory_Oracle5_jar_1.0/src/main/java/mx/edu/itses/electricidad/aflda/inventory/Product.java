/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.inventory;

/**
 *
 * @author ferlo
 */
public class Product {
    
    //Instance field declarations 

    private String NombreProducto;
    private double precio;
    private int existencias;
    private String elemento;
    private boolean active = true;
    
    
    //Constructor sin parametros
    //Permite crear un objeto Product con valores por defecto
    public Product(){
        
    }
    

    //Constructor con parametros
    //Ya inicializa los campos del Product al momento de crear el objeto
    public Product(String NombreProducto, double precio, int existencias, String elemento) {
        this.NombreProducto = NombreProducto;
        this.precio = precio;
        this.existencias = existencias;
        this.elemento = elemento;
        this.active = true;
    }

    //Los GET permiten obtienen el valor actual de cada campo
    //Los set permiten modificar el valor de cada campo
    public String getNombreProducto() {
        return NombreProducto;
    }

    public void setNombreProducto(String NombreProducto) {
        this.NombreProducto = NombreProducto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    
    public double ValorInventario(){
        return precio * existencias;
    }

    @Override
    public String toString() {
        return "Producto: " + "NombreProducto: " + NombreProducto + "\n" +
                " precio: " + precio + "\n" +
                " existencias: " + existencias + "\n" +
                " elemento: " + elemento + "\n" + 
                " Estatus del producto: " + (active ? "Activo" : "Descatalogado") + "\n";
    }
    
    
    
    
    
    
}
