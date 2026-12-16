import java.util.Scanner;

public class countdown2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        for (int n = keyboard.nextInt(); n > 0; n--)
            System.out.println(n);
    }
}
