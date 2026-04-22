import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double nota;
        do {
            System.out.print("Digite uma nota (0 a 10): ");
            nota = sc.nextDouble();
        } while (nota < 0 || nota > 10);
        
        System.out.println("Nota valida: " + nota);
        
        sc.close();
    }
}
