import java.util.Scanner;

public class flatterland {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print((keyboard.nextInt() - 1) * keyboard.nextInt());
    }
}
