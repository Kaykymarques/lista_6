import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        if (num == 0) {
            System.out.println("Nenhum numero digitado.");
        } else {
            int maior = num;
            int menor = num;
            
            while (num != 0) {
                if (num > maior) {
                    maior = num;
                }
                if (num < menor) {
                    menor = num;
                }
                System.out.print("Digite um numero (0 para parar): ");
                num = sc.nextInt();
            }
            
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);
        }
        
        sc.close();
    }
}
