package org.heidi;
import java.util.Scanner;
public class Comparacion {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        String nombre1 ="" , nombre2 ="" ;

        System.out.print("Ingresa nombre 1: ");
        nombre1 = entrada.nextLine();
        System.out.print("Ingresa nombre 2: ");
        nombre2 = entrada.nextLine();
        if(nombre1.equalsIgnoreCase(nombre2)){
            System.out.println("Los nombres son iguales");
        }
        else{
            System.out.println("Los nombres son diferentes");
            System.out.println("Prueba de cambio ");
        }

    }
}
