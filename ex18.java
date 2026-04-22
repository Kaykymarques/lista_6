import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int maiores50 = 0;
        int menores20 = 0;
        
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite um numero: ");
            int num = sc.nextInt();
            
            if (num > 50) {
                maiores50++;
            }
            if (num < 20) {
                menores20++;
            }
        }
        
        System.out.println("Maiores que 50: " + maiores50);
        System.out.println("Menores que 20: " + menores20);
        
        sc.close();
    }
}

