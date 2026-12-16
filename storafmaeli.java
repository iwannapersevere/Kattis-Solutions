import java.util.Scanner;

public class storafmaeli {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        if ((keyboard.nextInt() % 10) == 0)
            System.out.print("Jebb");
        else
            System.out.print("Neibb");
    }
}
