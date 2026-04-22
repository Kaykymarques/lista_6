import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            System.out.println("Dobro: " + (num * 2));
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        sc.close();
    }
}
