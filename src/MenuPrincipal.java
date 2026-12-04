/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CBTIS275
 */
import javax.swing.JOptionPane;
public class MenuPrincipal {
   
public static void main(String[]args){
    Loginjava pantalladeperla = new Loginjava();
    pantalladeperla.setVisible(true);
    /*inventario inventario = new inventario();
    
    String opcion;
    
    do{
      opcion = JOptionPane.showInputDialog("""
                                           SISTEMA DE INVENTARIO
                                           
                                           1.Registrar producto
                                           2.Mostrar productos
                                           3.Salir
                                           
                                           Elige una opcion:""");
       
    
      if(opcion == null){
          break;
      }
      switch(opcion){
          
          case"1":
           String nombre = JOptionPane.showInputDialog("Nombre:");
           if (nombre == null) break;
           
           String cantidadTexto = JOptionPane.showInputDialog("Cantidad:");
           if (cantidadTexto == null)break;
           
           String sku = JOptionPane.showInputDialog("SKU:");
           if (sku == null)break;
           
           String precioTexto = JOptionPane.showInputDialog("Precio:");
           if(precioTexto == null)break;
           
           String categoria = JOptionPane.showInputDialog("Categoria:");
           if (categoria == null)break;
           
           try{
               int cantidad = Integer.parseInt(cantidadTexto);
               
              double precio = Double.parseDouble(precioTexto);
              
              Producto producto = new Producto(nombre,cantidad,sku,precio,categoria);
              
              //inventario.agregarProducto(producto);
              JOptionPane.showMessageDialog(null,"Producto registrado correctamente");
              
           }catch(NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Cantidad o precio no valido");
           }
           break;
          case "2":
           inventario.mostrarProductos();
           break;
           
          case"3":
           JOptionPane.showMessageDialog(null, "Hasta pronto");
           break;
           
           default:
             JOptionPane.showMessageDialog(null,"Opcion no valida");
      }
      
    }while (!opcion.equals("3"));
*/
}
    }

