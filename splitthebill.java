import java.util.Scanner;

public class splitthebill {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n = keyboard.nextInt();
        
        int bill = 0;
        for (int m = keyboard.nextInt(); m > 0; m--)
            bill += keyboard.nextInt();
        
        if ((bill % n) == 0)
            System.out.print(1);
        else
            System.out.print(0);
    }
}
