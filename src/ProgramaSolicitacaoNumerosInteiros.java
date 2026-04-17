import java.util.Scanner;

public class ProgramaSolicitacaoNumerosInteiros {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int primeiroNumero = scanner.nextInt();

        System.out.print("Digite mais um número: ");
        int segundoNumero = scanner.nextInt();

        scanner.close();

        if (primeiroNumero > segundoNumero) {
            System.out.println("O número maior é: " + primeiroNumero);

        } else if (segundoNumero > primeiroNumero) {
            System.out.println("O número maior é: " + segundoNumero);

        } else {
            System.out.println("Os números são iguais!");

        }


    }


}
