package exemplos;
import java.util.Scanner;
public class questao4 {
    public static void main(String[] args) {

    }

    public class ContaAgua {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            double consumo;

            System.out.print("Digite o consumo (m³): ");
            consumo = sc.nextDouble();

            while (consumo != 0) {

                double valor;

                if (consumo <= 15) {
                    valor = 35.0;
                } else if (consumo <= 30) {
                    valor = 35.0 + (consumo - 15) * 4.5;
                } else {
                    valor = 35.0
                            + (15 * 4.5)
                            + (consumo - 30) * 7.0;
                }

                System.out.println("Valor da conta: R$ " + valor);

                System.out.print("Digite o consumo (0 para sair): ");
                consumo = sc.nextDouble();
            }

            sc.close();
        }
    }
}

