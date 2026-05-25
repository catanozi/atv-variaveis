import java.util.Scanner;

public class Variaveis {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem-vindo!");

        System.out.println("Digite o seu nome completo: ");
        String nome = scanner.nextLine();

        System.out.println("Agora digite seu CPF: ");
        String cpf = scanner.nextLine();

        System.out.println("Agora digite a sua idade: ");
        int idade = scanner.nextInt();

        System.out.println("Agora digite o seu peso: ");
        double peso = scanner.nextDouble();

        System.out.println("Agora digite a sua altura: ");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Qual é o seu estado civil: ");
        String estadoCivil = scanner.nextLine();

        scanner.close();

        System.out.println("Seu nome é " + nome);
        System.out.println("Seu CPF é " + cpf);
        System.out.println("Sua idade é " + idade + " anos");
        System.out.println("Seu peso é " + peso + " kg");
        System.out.println("Sua altura é " + altura + " m");
        System.out.println("Seu estado civil é " + estadoCivil);
    }
}