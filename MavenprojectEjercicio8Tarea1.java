/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenprojectejercicio8tarea1;

/**
 *
 * @author Benjamin Sebastian Condemaita Chica
 */
import java.util.Scanner;
public class MavenprojectEjercicio8Tarea1 {

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Ingrese la contrasena: "); 
        String contrasena = sc.nextLine(); 
 
        while (!contrasena.equals("java2026")) { 
            System.out.print("Contrasena incorrecta. Intente nuevamente: "); 
            contrasena = sc.nextLine(); 
        } 
 
        System.out.println("Acceso concedido."); 
    } 
} 
