import java.util.Scanner;

public class aldur {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        int min = Integer.MAX_VALUE;
        for (int n = keyboard.nextInt(); n > 0; n--)
            min = Math.min(min, keyboard.nextInt());
        
        System.out.print(min);
    }
}
