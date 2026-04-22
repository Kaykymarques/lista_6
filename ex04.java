import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double soma = 0;
        int count = 0;
        System.out.print("Digite um numero (negativo para parar): ");
        int num = sc.nextInt();
        
        while (num >= 0) {
            if (num > 0) {
                soma += num;
                count++;
            }
            System.out.print("Digite um numero (negativo para parar): ");
            num = sc.nextInt();
        }
        
        if (count == 0) {
            System.out.println("Nenhum numero positivo.");
        } else {
            System.out.printf("Media dos positivos: %.2f\n", soma / count);
        }
        
        sc.close();
    }
}
