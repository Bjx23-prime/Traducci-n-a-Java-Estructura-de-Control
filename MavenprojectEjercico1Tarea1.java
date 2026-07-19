/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico1tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico1Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese su nombre: "); 
        String nombre = sc.nextLine(); 
        System.out.print("Ingrese su edad: "); 
        int edad = sc.nextInt(); 
        sc.nextLine(); 
        System.out.print("Ingrese su carrera: "); 
        String carrera = sc.nextLine(); 
        System.out.print("Ingrese su estatura: "); 
        double estatura;
        estatura = sc.nextDouble();
 
        System.out.println("\nDatos ingresados:"); 
        System.out.println("Nombre: " + nombre); 
        System.out.println("Edad: " + edad); 
        System.out.println("Carrera: " + carrera); 
        System.out.println("Estatura: " + estatura); 
    } 
} 
