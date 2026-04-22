import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int somaPares = 0;
        int somaImpares = 0;
        System.out.print("Digite um numero (0 para parar): ");
        int num = sc.nextInt();
        
        while (num != 0) {
            if (num % 2 == 0) {
                somaPares += num;
            } else {
                somaImpares += num;
            }
            System.out.print("Digite um numero (0 para parar): ");
            num = sc.nextInt();
        }
        
        System.out.println("Soma dos pares: " + somaPares);
        System.out.println("Soma dos impares: " + somaImpares);
        
        sc.close();
    }
}
