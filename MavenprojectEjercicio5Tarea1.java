/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio5tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio5Tarea1 {

     public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese una calificacion entre 0 y 10: "); 
        double calificacion = sc.nextDouble(); 
 
        if (calificacion >= 9 && calificacion <= 10) { 
            System.out.println("Excelente"); 
        } else if (calificacion >= 8) { 
            System.out.println("Muy Bueno"); 
        } else if (calificacion >= 7) { 
            System.out.println("Bueno"); 
        } else if (calificacion >= 5) { 
            System.out.println("Regular"); 
        } else if (calificacion >= 0) { 
            System.out.println("Deficiente"); 
        } else { 
            System.out.println("Calificacion no valida"); 
        } 
    } 
} 