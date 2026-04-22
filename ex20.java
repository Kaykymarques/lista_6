import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double total = 0;
        System.out.print("Digite o valor do produto (0 para parar): ");
        double valor = sc.nextDouble();
        
        while (valor != 0) {
            total += valor;
            System.out.print("Digite o valor do produto (0 para parar): ");
            valor = sc.nextDouble();
        }
        
        System.out.printf("Total da compra: %.2f\n", total);
        
        double finalValue = total;
        if (total > 500) {
            double desconto = total * 0.10;
            finalValue = total - desconto;
            System.out.printf("Desconto de 10%%: %.2f\n", desconto);
        }
        System.out.printf("Valor final: %.2f\n", finalValue);
        
        sc.close();
    }
}

