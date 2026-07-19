/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio2tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio2Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese el primer numero: "); 
        int a = sc.nextInt(); 
        System.out.print("Ingrese el segundo numero: "); 
        int b = sc.nextInt(); 
 
        System.out.println("Suma: " + (a + b)); 
        System.out.println("Resta: " + (a - b)); 
        System.out.println("Multiplicacion: " + (a * b)); 
        System.out.println("Division: " + (a / b)); 
        System.out.println("Residuo: " + (a % b)); 
    } 
} 
