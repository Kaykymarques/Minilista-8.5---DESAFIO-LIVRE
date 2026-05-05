package exemplos;

import java.util.Scanner;

public class questao5{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double popA = 50000;
        double popB = 150000;

        System.out.print("Digite a taxa de crescimento de A (%): ");
        double taxaA = scanner.nextDouble();

        int anos = 0;

        while (popA < popB) {

            // crescimento anual
            popA = popA + (popA * taxaA / 100);
            popB = popB + (popB * 1.5 / 100);

            anos++;

            double diferenca = popB - popA;

            if (diferenca < 10000 || anos % 5 == 0) {
                System.out.println("Atenção: Cidades se aproximando em tamanho!");
            }

            System.out.println("Ano: " + anos);
            System.out.println("População A: " + (int)popA);
            System.out.println("População B: " + (int)popB);
            System.out.println("----------------------");
        }

        System.out.println("A cidade A alcançou ou ultrapassou a cidade B em " + anos + " anos.");

        scanner.close();
    }
}

