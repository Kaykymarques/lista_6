import java.util.Scanner;

public class ex09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int count = 0;
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            if (num >= 20 && num <= 80) {
                count++;
            }
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        System.out.println("Quantidade de valores entre 20 e 80: " + count);
        
        sc.close();
    }
}
