/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio7tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio7Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int cantidad = 0; 
        int suma = 0; 
        System.out.print("Ingrese un numero positivo o negativo para terminar: "); 
        int numero = sc.nextInt(); 
 
        while (numero >= 0) { 
            cantidad++; 
            suma += numero; 
            System.out.print("Ingrese un numero positivo o negativo para terminar: "); 
            numero = sc.nextInt(); 
        } 
 
        System.out.println("Cantidad de numeros ingresados: " + cantidad); 
        System.out.println("Suma total: " + suma); 
    } 
} 
