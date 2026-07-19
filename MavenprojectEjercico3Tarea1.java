/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico3tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico3Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese su edad: "); 
        int edad = sc.nextInt(); 
 
        if (edad >= 18) { 
            System.out.println("Es mayor de edad."); 
        } 
    } 
} 