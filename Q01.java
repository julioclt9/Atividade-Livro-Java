import java.util.Scanner;

class Carro {
    String placa;
    int anoFabricacao;

    double calcularImposto(int anoAtual) {
        int idade = anoAtual - anoFabricacao;

        if (idade >= 10) {
            return 0;
        } else {
            double imposto = 500 - (idade * 100);

            if (imposto < 100) {
                imposto = 100;
            }

            return imposto;
        }
    }
}

public class Q01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Carro[] carros = new Carro[5];

        System.out.print("Digite o ano atual: ");
        int anoAtual = scanner.nextInt();

        for (int i = 0; i < 5; i++) {

            carros[i] = new Carro();

            System.out.println("\nCarro " + (i + 1));

            System.out.print("Digite a placa: ");
            carros[i].placa = scanner.next();

            System.out.print("Digite o ano de fabricação: ");
            carros[i].anoFabricacao = scanner.nextInt();
        }

        // a) Mostrar imposto de cada carro
        System.out.println("\n--- IMPOSTOS ---");

        double total = 0;
        int quantidadeSemImposto = 0;

        for (int i = 0; i < 5; i++) {

            double imposto = carros[i].calcularImposto(anoAtual);

            System.out.println(
                "Placa: " + carros[i].placa +
                " | Imposto: R$ " + imposto
            );

            total += imposto;

            if (imposto == 0) {
                quantidadeSemImposto++;
            }
        }

        // b) Total dos impostos
        System.out.println("\nTotal dos impostos: R$ " + total);

        // c) Quantidade de carros sem imposto
        System.out.println(
            "Carros que não pagam imposto: " +
            quantidadeSemImposto
        );

        scanner.close();
    }
}