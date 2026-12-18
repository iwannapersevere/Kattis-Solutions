import java.util.Scanner;

public class bestagjofin {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int n = keyboard.nextInt();
        
        String bestName = "";
        int bestGift = -1;
        
        for (int i = 0; i < n; i++) {
            String name = keyboard.next();
            int gift = keyboard.nextInt();
            
            if (gift > bestGift) {
                bestName = name;
                bestGift = gift;
            }
            
        }
        
        System.out.print(bestName);
    }
}
