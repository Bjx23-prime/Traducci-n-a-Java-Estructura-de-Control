/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico4tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico4Tarea1 {

   public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese la nota: "); 
        double nota = sc.nextDouble(); 
 
        if (nota >= 7) { 
            System.out.println("Aprobado"); 
        } else { 
            System.out.println("Reprobado"); 
        } 
    } 
} 