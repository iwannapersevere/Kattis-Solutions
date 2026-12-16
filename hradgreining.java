import java.util.Scanner;

public class hradgreining {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        if (keyboard.nextLine().contains("COV"))
            System.out.print("Veikur!");
        else
            System.out.print("Ekki veikur!");
    }
}
