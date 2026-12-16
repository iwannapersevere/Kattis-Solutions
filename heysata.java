import java.util.Scanner;

public class heysata {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        keyboard.nextLine();
        
        String needle = keyboard.nextLine();
        if ((keyboard.nextLine()).contains(needle))
            System.out.print("Unnar fann hana!");
        else
            System.out.print("Unnar fann hana ekki!");
    }
}
