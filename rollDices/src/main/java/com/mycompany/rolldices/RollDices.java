/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldices;

/**
 *
 * @author Jonathan Rosero
 */
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ferrs
 */
public class RollDices {

    public static int rollDices() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    public static void main(String[] args) {

        Scanner data = new Scanner(System.in);

        int lives = 5, dice1, dice2;
        String player_name, key;

        int launch = 0;
        int even = 0;
        int odd = 0;
        int equal = 0;
        int consecutiveEqual = 0;

        System.out.println(":::WELCOME TO ROLL DICES:::");
        System.out.print("Ingrese el nombre del jugador: ");
        player_name = data.nextLine();

        System.out.println("\nPresione cualquier tecla para iniciar el juego");
        key = data.nextLine();

        while (lives > 0) {

            launch++;

            dice1 = rollDices();
            dice2 = rollDices();

            System.out.println("\nL" + launch);
            System.out.println("Nombre del jugador: " + player_name);
            System.out.println("Vidas del jugador: " + lives);
            System.out.println("Dice1: " + dice1);
            System.out.println("Dice2: " + dice2);

            int sum = dice1 + dice2;

            System.out.println("Suma: " + sum);

            // Suma impar
            if (sum % 2 != 0) {
                lives--;
                odd++;
                System.out.println("La suma es impar. Pierde una vida.");
            } else {
                even++;
                System.out.println("La suma es par. El juego continua.");
            }

            // Par de seis
            if (dice1 == 6 && dice2 == 6) {
                lives++;
                System.out.println("Par de seis. Gana una vida.");
            }

            // Dados iguales
            if (dice1 == dice2) {
                equal++;
                consecutiveEqual++;

                System.out.println("Dados iguales");
                System.out.println("Iguales consecutivos: " + consecutiveEqual);
            } else {
                consecutiveEqual = 0;
            }

            System.out.println("Vidas actuales: " + lives);

            // YOU WIN
            if (consecutiveEqual == 3) {
                System.out.println("\nYOU WIN");
                break;
            }

            // GAME OVER
            if (lives == 0) {
                System.out.println("\nGAME OVER");
                break;
            }

            System.out.println("\nPresione cualquier tecla para el siguiente lanzamiento...");
            key = data.nextLine();
        }

        System.out.println("\nREPORTE FINAL");
        System.out.println("Nombre del jugador: " + player_name);
        System.out.println("Numero total de lanzamientos: " + launch);
        System.out.println("Total de tiros con suma par: " + even);
        System.out.println("Total de tiros con suma impar: " + odd);
        System.out.println("Total de tiros con dados iguales: " + equal);

        data.close();
    }


   
    }

