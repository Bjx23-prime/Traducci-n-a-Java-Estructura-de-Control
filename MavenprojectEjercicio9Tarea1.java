/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio9tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio9Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese un numero entero: "); 
        int numero = sc.nextInt(); 
 
        for (int i = 1; i <= 12; i++) { 
            System.out.println(numero + " x " + i + " = " + (numero * i)); 
        } 
    } 
} 
