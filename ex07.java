import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int soma = 0;
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite um numero: ");
            int num = sc.nextInt();
            if (num > 50) {
                soma += num;
            }
        }
        
        System.out.println("Soma dos maiores que 50: " + soma);
        
        sc.close();
    }
}
