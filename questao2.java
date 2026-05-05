package exemplos;

public class questao2 {
    public static void main(String[] args) {


        int a = 0;
        int b = 1;
        int soma = 0;
        while (b < 50000) {
            // verificar se e impar ou multiplo de 3
            if (b % 2 != 0 && b % 3 == 0){
                soma += b;

            }

            int proximo = a + b;
            a = b;
            b = proximo;
        }
        System.out.println("soma final:" + soma );
    }
}
