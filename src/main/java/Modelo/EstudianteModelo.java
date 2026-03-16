/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author NELSON MURILLO B
 */
public class EstudianteModelo {
    
    private int codigo;
    
    private String nombre;
    
    private double math;
    
    private double tech;
    
     public EstudianteModelo() {
    }
     
     public EstudianteModelo(int codigo, String nombre, double math, double tech) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.math = math;
        this.tech = tech;

    }
     
      //getters y los setters
    public int getCodigo() {
        return codigo;
    }
    
     public String getNombre() {
        return nombre;
    }
     
     public double getMath() {
        return math;
    }
     
     public double getTech() {
        return tech;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    
     public void setNombre(String nombre) {
        this.nombre = nombre;
    }
     
     public void setMath(double math) {
        this.math = math;
    }
     
     public void setTech(double tech) {
        this.tech = tech;
    } 
    
      public double calcularPromedio(){
          return (this.math * 0.4) + (this.tech * 0.6);
      }
     
    public String obtenerEstado() {
    
    double promedio = calcularPromedio();
    
    if (promedio < 3) {
        return "Reprobo";
    } else {
        return "Aprobo";
    }
}

     
}
