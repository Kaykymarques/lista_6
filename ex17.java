import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int soma = 0;
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            if (num % 2 == 0) {
                soma += num;
            }
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        System.out.println("Soma dos pares: " + soma);
        
        sc.close();
    }
}

