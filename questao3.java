package exemplos;
import java.util.Scanner;
public class questao3 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            double n1, n2, n3;

            System.out.print("Digite a primeira nota: ");
            n1 = scanner.nextDouble();

            while (n1 >= 0) {

                System.out.print("Digite a segunda nota: ");
                n2 = scanner.nextDouble();

                System.out.print("Digite a terceira nota: ");
                n3 = scanner.nextDouble();

                double maior, meio, menor;

                // descobrindo maior, meio e menor
                if (n1 >= n2 && n1 >= n3) {
                    maior = n1;
                    if (n2 >= n3) {
                        meio = n2;
                        menor = n3;
                    } else {
                        meio = n3;
                        menor = n2;
                    }
                } else if (n2 >= n1 && n2 >= n3) {
                    maior = n2;
                    if (n1 >= n3) {
                        meio = n1;
                        menor = n3;
                    } else {
                        meio = n3;
                        menor = n1;
                    }
                } else {
                    maior = n3;
                    if (n1 >= n2) {
                        meio = n1;
                        menor = n2;
                    } else {
                        meio = n2;
                        menor = n1;
                    }
                }

                // média ponderada
                double media = (maior * 5 + meio * 3 + menor * 2) / 10;

                // verificação
                if (media >= 7 && n1 >= 4 && n2 >= 4 && n3 >= 4) {
                    System.out.println("Aprovado Especial");
                } else {
                    System.out.println("Não se qualificou");
                }

                System.out.println("Média: " + media);

                // repetir
                System.out.print("\nDigite a primeira nota (negativo para sair): ");
                n1 = scanner.nextDouble();
            }

            scanner.close();
        }
    }

