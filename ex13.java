import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int count = 0;
        int soma = 0;
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            count++;
            soma += num;
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        double media = count > 0 ? (double) soma / count : 0;
        System.out.println("Quantidade: " + count);
        System.out.println("Soma total: " + soma);
        System.out.printf("Media: %.2f\n", media);
        
        sc.close();
    }
}
