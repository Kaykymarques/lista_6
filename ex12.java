import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um numero maior que 1: ");
        double n = sc.nextDouble();
        int divs = 0;
        
        while (n > 1) {
            n /= 2;
            divs++;
        }
        
        System.out.println("Numero de divisoes: " + divs);
        
        sc.close();
    }
}
