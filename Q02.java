import java.time.Year;
import java.util.Scanner;

class PESSOA {
    private String nome;
    private int idade;

    public int idadeEmMeses() {
        return idade * 12;
    }

    public int idadeEm2050() {
        int anoAtual = Year.now().getValue();
        return idade + (2050 - anoAtual);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}

public class Q02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PESSOA pessoa = new PESSOA();

        System.out.print("Digite o nome: ");
        pessoa.setNome(scanner.nextLine());

        System.out.print("Digite a idade: ");
        pessoa.setIdade(scanner.nextInt());

        System.out.println("\nNome: " + pessoa.getNome());
        System.out.println("Idade em meses: " + pessoa.idadeEmMeses());
        System.out.println("Idade em 2050: " + pessoa.idadeEm2050());

        scanner.close();
    }
}