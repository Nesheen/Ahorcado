package org.example;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
//la idea es armar un ahorcado

public class Main {
    public static void main(String[] args) {

        String filePath ="src/main/java/org/example/palabras.txt";
        ArrayList<String> palabras = new ArrayList<>();

        try(BufferedReader lector =new BufferedReader(new FileReader(filePath) )){
            String line;
            while((line= lector.readLine())!=null){
                palabras.add(line.trim());
            }

        }catch(FileNotFoundException e){
            System.out.println("No se pudo encontrar el archivo");
        }
        catch (IOException e){
            System.out.println("Algó salio mal :/");
        }

        Random random = new Random();

        Scanner scanner = new Scanner(System.in);
        String palabra = palabras.get(random.nextInt(palabras.size()));
        ArrayList<Character> estado_palabra = new ArrayList<>();
        int intentos_equivocados = 0;

        for (int i = 0; i <palabra.length();i++){
            estado_palabra.add('_'); // uso '' y no "" por que son chars y no strings
        }

        System.out.println("************************ ");
        System.out.println("Bienvienida al ahorcado by Neyén ! ");
        System.out.println("************************ ");

        while (intentos_equivocados<6){

            System.out.print(dibujar_vago(intentos_equivocados));
            System.out.print("Palabra: ");

            for (char c :estado_palabra){
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Adivina alguna letra:");
            char adivinanza = scanner.next().toLowerCase().charAt(0); // <-- cualquier cosa que reciba el programa se pone en minuscula

            if(palabra.indexOf(adivinanza)>=0){
                System.out.println("Letra correcta! \n");

                for(int i = 0; i < palabra.length(); i++){
                    if(palabra.charAt(i)==adivinanza){
                        estado_palabra.set(i,adivinanza);
                    }
                }
                if(!estado_palabra.contains('_')){
                    System.out.println(dibujar_vago(intentos_equivocados));
                    System.out.println("GANASTE!!!");
                    System.out.println("La palabra era: "+ palabra);
                    break;
                }

            }else{
                intentos_equivocados++;
                System.out.println("Letra incorrecta! \n");
            }
        }
        if (intentos_equivocados >= 6){
            System.out.print(dibujar_vago(intentos_equivocados));
            System.out.println("PERDISTE!!!");
            System.out.println("La palabra era: " + palabra);
        }
        scanner.close();
    }

    static String dibujar_vago(int intentos_equivocados){
        return switch (intentos_equivocados){
            case 0 -> """
                      
                      
                      
                      """;
            case 1 -> """
                       o
                       
                      
                      """;
            case 2 -> """
                       o
                       |
                       
                      """;

            case 3 -> """
                       o
                      /|
                       
                      """;

            case 4 -> """
                       o
                      /|\\
                       
                      """;
            case 5 -> """
                       o
                      /|\\
                      / 
                      """;
            case 6 -> """
                       o
                      /|\\
                      / \\
                      """;
            default -> "";
        };
    }
}