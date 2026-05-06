import java.util.Scanner;

class Carro {
    String nome;
    double preco;

    // Construtor
    Carro(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
}

public class ExercicioObjetos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Carro[] carros = new Carro[50];

        System.out.print("Quantos carros você deseja cadastrar? (máx 50): ");
        int quantidade = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        if (quantidade > 50) {
            System.out.println("Limite máximo é 50 carros.");
            quantidade = 50;
        }

        // Cadastro dos carros
        for (int i = 0; i < quantidade; i++) {
            System.out.println("\nCarro " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Preço: ");
            double preco = scanner.nextDouble();
            scanner.nextLine(); // limpar buffer

            carros[i] = new Carro(nome, preco);
        }

        // Exibição
        double somaTotal = 0;

        System.out.println("\n--- Lista de Carros ---");
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Nome: " + carros[i].nome);
            somaTotal += carros[i].preco;
        }

        System.out.println("\nQuantidade de carros: " + quantidade);
        System.out.println("Soma total dos preços: R$ " + somaTotal);

        scanner.close();
    }
}