import java.util.Scanner;

public class takkar {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int diff = keyboard.nextInt() - keyboard.nextInt();
        
        if (diff > 0)
            System.out.print("MAGA!");
        else if (diff == 0)
            System.out.print("WORLD WAR 3!");
        else
            System.out.print("FAKE NEWS!");
    }
}
