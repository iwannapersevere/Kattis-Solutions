import java.util.Scanner;

public class skak {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int x = keyboard.nextInt(), y = keyboard.nextInt();
        
        if ((keyboard.nextInt() == x) || (keyboard.nextInt() == y))
            System.out.print(1);
        else
            System.out.print(2);
    }
}
