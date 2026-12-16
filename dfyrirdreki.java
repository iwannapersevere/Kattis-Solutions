import java.util.Scanner;

public class dfyrirdreki {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int a = keyboard.nextInt(), b = keyboard.nextInt(), c = keyboard.nextInt();
        int disc = (b * b) - ((a * c) * 4);
        
        if (disc > 0)
            System.out.print(2);
        else if (disc == 0)
            System.out.print(1);
        else
            System.out.print(0);
    }
}
