import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class CalculadoraApp {

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        Double valorUm;
        Double valorDois;
        String operacao;
        boolean continuar;

        try {
        do {
            System.out.println("Digite o valor um: ");
            valorUm = scanner.nextDouble();

            System.out.println("Digite a operação:  ");
            operacao = scanner.next();

            System.out.println("Digite outro valor: ");
            valorDois = scanner.nextDouble();

            System.out.println("Resultado: " + realizarCalculo(valorUm, valorDois, operacao));

            continuar = verificarNovaOperacao();

        } while (continuar);
        }catch (InputMismatchException ex){
            System.out.println("Os valores devem ser numéricos!");
        }
    }

        public static boolean verificarNovaOperacao() {
            Scanner sc = new Scanner(System.in);

            System.out.println("Deseja continuar? (S ou N): ");
            return !sc.nextLine().toUpperCase(Locale.ROOT).equals("N");
        }

    //classe Double para realizar a operacao
    public static Double realizarCalculo(Double valorUm, Double valorDois, String operacao) {
        Double respostaCalculo = 0.0;

        //avalia o valor de opcao
        switch (operacao) {
            //define o que fazer para cada valor
            case "+":
                respostaCalculo = valorUm + valorDois;
                //impede que o codigo continue executando os proximos casos
                break;
            case "-":
                respostaCalculo = valorUm - valorDois;
                break;
            case "*":
                respostaCalculo = valorUm * valorDois;
                break;
            case "/":
                respostaCalculo = valorUm / valorDois;
                break;
            //se nenhum case corresponder
            default:
                System.out.println("Operação Inválida!");
        }
        return respostaCalculo;
    }

}

