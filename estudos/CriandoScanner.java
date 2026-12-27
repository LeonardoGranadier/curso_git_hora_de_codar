package estudos;

import java.util.Scanner; // 1. Importa a classe Scanner

public class CriandoScanner {
    public static void main(String[] args) {
        // 2. Cria o objeto Scanner vinculado à entrada padrão (teclado)
        Scanner sc = new Scanner(System.in);

        // Lendo uma String (texto completo da linha)
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        // Lendo um número inteiro
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        // Lendo um número decimal
        System.out.print("Digite sua altura (ex: 1,75): ");
        double altura = sc.nextDouble();

        // Exibindo os dados lidos
        System.out.printf("\nOlá, %s! Você tem %d anos e %.2fm de altura.%n", nome, idade, altura);

        // 3. Fecha o Scanner para liberar recursos
        sc.close();
    }
}
