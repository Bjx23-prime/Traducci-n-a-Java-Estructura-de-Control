/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercico6tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercico6Tarea1 {

   public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese un numero entre 1 y 7: "); 
        int dia = sc.nextInt(); 
 
        switch (dia) { 
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miercoles");
            case 4 -> System.out.println("Jueves");
            case 5 -> System.out.println("Viernes");
            case 6 -> System.out.println("Sabado");
            case 7 -> System.out.println("Domingo");
            default -> System.out.println("Numero no valido"); 
        } 
    } 
} 