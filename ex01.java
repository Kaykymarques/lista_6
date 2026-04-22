import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o limite: ");
        int limite = sc.nextInt();
        int soma = 0;
        
        while (soma <= limite) {
            System.out.print("Digite um numero: ");
            int num = sc.nextInt();
            soma += num;
        }
        
        System.out.println("Soma total: " + soma);
        
        sc.close();
    }
}
