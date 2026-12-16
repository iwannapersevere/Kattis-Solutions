import java.util.Scanner;

public class reduplikation {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print(keyboard.nextLine().repeat(keyboard.nextInt()));
    }
}
