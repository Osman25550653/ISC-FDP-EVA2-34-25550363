/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_primo_34;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_PRIMO_34 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int numero;
        boolean esPrimo = true;

        System.out.print("Ingresa un número: ");
        numero = captu.nextInt();

        if (numero <= 1) {
            esPrimo = false; // 0 y 1 no son primos
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    esPrimo = false; // Si se puede dividir por otro número, no es primo
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println("El número " + numero + " es primo.");
        } else {
            System.out.println("El número " + numero + " no es primo.");
        }

        captu.close();
    }
}
        
        
    

