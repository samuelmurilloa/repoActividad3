/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import java.util.Scanner;
/**
 *
 * @author NELSON MURILLO B
 */
public class Vista {
     private Scanner scanner;
     public Vista(){
    scanner = new Scanner(System.in);
     }
     
    //metodo para  pedir  los numeros
    
  public int pedirCodigo(String orden){
    
    int codigo;
    
    do {
        System.out.println("Ingresa el " + orden + " del estudiante (mayor a 21000): ");
        codigo = scanner.nextInt();
        
        if (codigo <= 21000) {
            System.out.println(" Codigo invalido. Debe ser mayor a 21000.");
        }
        
    } while (codigo <= 21000);
    
    scanner.nextLine(); // esto lo limpia, porque con el string corta entre int e int
    
    return codigo;
}

    
    public String pedirNombre(String orden){
    System.out.println("Ingresa el "+orden+" del estudiante: ");
    return scanner.nextLine();
    }
    public double pedirMath(String orden){
        double math;
        
    do {
        System.out.println("Ingresa la nota de " + orden + " del estudiante (entre 0 y 5): ");
        math = scanner.nextDouble();
        
        if (math < 0 || math > 5) {
            System.out.println(" nota invalida. Debe ser un valor entre 0 y 5.");
        }
        
    } while (math < 0 || math > 5);
    
     return math;
    
    }
    
      public double pedirTech(String orden){
        double tech;
        
    do {
        System.out.println("Ingresa la nota de " + orden + " del estudiante (entre 0 y 5): ");
        tech = scanner.nextDouble();
        
        if (tech < 0 || tech > 5) {
            System.out.println(" nota invalida. Debe ser un valor entre 0 y 5.");
        }
        
    } while (tech < 0 || tech > 5);
    
     return tech;
    
    }
    
      
     
     public void mostrarResultado(String nombre, int codigo, double promedio, String estado) {
    System.out.println("----- RESULTADO FINAL -----");
    System.out.println("Estudiante: " + nombre);
    System.out.println("Codigo: " + codigo);
    System.out.println("Promedio final: " + promedio);
    System.out.println("---------------------------");
    System.out.println("Estado: " + estado);
}
     
     
}
