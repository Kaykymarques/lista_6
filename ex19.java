import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double soma = 0;
        int count = 0;
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            if (num > 100) {
                soma += num;
                count++;
            }
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        if (count == 0) {
            System.out.println("Nenhum numero maior que 100.");
        } else {
            System.out.printf("Media maiores que 100: %.2f\n", soma / count);
        }
        
        sc.close();
    }
}

