package Variaveis;

import java.util.Scanner;

public class EntradaDeDados {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome;
        System.out.println("Digite seu nome: ");
        nome = entrada.nextLine();
        System.out.println("Você digitou " + nome);


        int nota;
        System.out.println("digite a nota; ");
        nota = entrada.nextInt();
        System.out.println("A sua nota foi: " + nota);


        int raio;
        System.out.println("Digite o raio; ");
        raio = entrada.nextInt();
        double area = Math.PI * Math.pow(raio, 2);
        double perimetro = 2 * Math.PI * raio;

        entrada.close();
    }


}
