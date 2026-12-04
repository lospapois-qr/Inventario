/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CBTIS275
 */
import java.util.ArrayList;  

public class inventario {
 private ArrayList<Producto>producto;
 
 public inventario(){
  producto = new ArrayList<>();   
 }
 public void mostrarProductos(){
     for(Producto p : producto){
         System.out.println("Nombre:"+ p.getNombre());
         System.out.println("Cantidad:"+ p.getCantidad());
         System.out.println("SKU:"+ p.getSku());
         System.out.println("Precio"+ p.getPrecio());
         System.out.println("Categoria:"+ p.getCategoria());
         System.out.println("------------------------");
     }
 }
}
