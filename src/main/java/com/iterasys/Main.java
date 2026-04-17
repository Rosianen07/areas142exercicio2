// 1 - Bibliotecas / Imports

// 1.5 - Pacotes
package com.iterasys;



// 2 - Classe
public class Main {
    // 2.1 Atibutos

    // 2.2 Metodos e funções
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
    public static int quadrado (int num1) { 
        int resultado = num1 * num1;
        System.out.println("A área do quadrado com " + num1 + "cm é " + resultado + "cm²"); 
        return resultado; 
    }

    public static int retangulo (int num1, int num2) {
        int resultado = num1 * num2;
        System.out.println("A área do retângulo com " + num1 + "cm de comprimento e " + num2 + "cm de altura é " + resultado + "cm²");
        return resultado;
    }

    public static double circulo(double num1) {
        double resultadoraio = num1 * num1;
        double resultado = resultadoraio * 3.14;
        System.out.println("A área do circulo com " + num1 + "cm de raio é aproximadamente " + resultado + "cm²");
        return resultado;

    }

    public static double triangulo(double num1, double num2) {
        double resultado = (num1 * num2)/2;
        System.out.println("A área do triangulo com base de " + num1 + "cm e altura de " + num2 + "cm é " + resultado + "cm²");
        return resultado;
        }
    }