/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

import Modelo.EstudianteModelo;
import Vista.Vista;
        
/**
 *
 * @author NELSON MURILLO B
 */
public class POOTALLERPUNTO3 {

    public static void main(String[] args) {
        //instanciar
       EstudianteModelo modelo = new  EstudianteModelo();
       Vista vista = new Vista();
       
       int cod1 = vista.pedirCodigo("codigo");
       
       String nom1 = vista.pedirNombre("Nombre");
       
       double mat1 = vista.pedirMath("Nota math");
       
       double tec1 = vista.pedirTech("Nota tech");
       
        modelo.setCodigo(cod1);
        
        modelo.setNombre(nom1);
        
        modelo.setMath(mat1);
         
        modelo.setTech(tec1); 
        
        
double promedio = modelo.calcularPromedio();
String estado = modelo.obtenerEstado();

 vista.mostrarResultado( nom1, cod1, promedio, estado);
    
      
    }
}
