import java.util.Scanner;

public class Segunda {
    public static void main (String[] args) {
        double valorCompra;
        int opcaoPagamento;
        Scanner scanner = new Scanner(System.in);
        System.out.print ("Digite o valor da compra: ");
        valorCompra = scanner.nextDouble();
        System.out.print ("Digite: \n1 - a vista \n2 - a prazo \n-->");
        opcaoPagamento = scanner.nextInt();

        if (opcaoPagamento == 1) {
            System.out.print ("Digite \n1 - pix \n2 - débito \n -->");
            int formaPagamento = scanner.nextInt();
            if (formaPagamento == 1) {
                double desconto = 10.0/100 * valorCompra;
                double valorFinal = valorCompra - desconto;
                System.out.printf("Desconto = R$ %.2f\n", desconto);
                System.out.printf("Valor a pagar = R$ %.2f\n", valorFinal);
            }
            else if (formaPagamento == 2) {
                double desconto = 5.0/100 * valorCompra;
                double valorFinal = valorCompra - desconto;
                System.out.printf("Desconto = R$ %.2f\n", desconto);
                System.out.printf("Valor a pagar = R$ %.2f\n", valorFinal);
            }
            else {
                System.out.println("Forma de pagamento inválida");
            }
        }
        else if (opcaoPagamento == 2) {
            System.out.println("Escolha o número de parcelas (2/3: ");
            int parcelas = scanner.nextInt();
            if (parcelas == 2) {
                System.out.printf("Valor de cada parcela  = R$ %.2f\n", valorCompra/2);
            }
            else if (parcelas == 3) {
                double acrescimo = 10.0/100 * valorCompra;
                double valorFinal = valorCompra + acrescimo;
                double valorParcela = valorFinal /3;
                System.out.printf("Voce tem um acrescimo de R$ %.2f\n", acrescimo);
                System.out.printf("Valor final da compra = R$ %.2f\n", valorFinal);
                System.out.printf("Valor de cada parcela = R$ %2.f\n", valorParcela);

            }
            else {
                System.out.println("Numero de parcela inválido");
            }
        }
        else {
            System.out.println("Opção inválida");
        }


        scanner.close();

    }
}
