import java.util.Scanner;

public class whichisgreater {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        if (keyboard.nextInt() > keyboard.nextInt())
            System.out.print(1);
        else
            System.out.print(0);
    }
}
