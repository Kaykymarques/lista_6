import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o valor inicial: ");
        double val = sc.nextDouble();
        int reps = 0;
        
        while (val <= 1000) {
            val *= 1.05;
            reps++;
        }
        
        System.out.println("Repeticoes necessarias: " + reps);
        
        sc.close();
    }
}
