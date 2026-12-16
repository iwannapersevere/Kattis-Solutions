import java.util.Scanner;

public class twostones {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        if ((keyboard.nextInt() % 2) == 0)
            System.out.print("Bob");
        else
            System.out.print("Alice");
    }
}
