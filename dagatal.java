import java.util.Scanner;

public class dagatal {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int m = keyboard.nextInt();
        
        int d = switch(m) {
            case 2 -> 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
        
        System.out.print(d);
    }
}
