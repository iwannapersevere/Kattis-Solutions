import java.util.Scanner;

public class vidsnuningur {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(keyboard.nextLine());
        System.out.print(sb.reverse());
    }
}
