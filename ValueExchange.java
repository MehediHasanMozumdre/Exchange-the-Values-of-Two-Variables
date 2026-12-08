import java.util.Scanner;

public class ValueExchange {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int x, y, hold;

        System.out.print("Enter value of X: ");
        x = input.nextInt();

        System.out.print("Enter value of Y: ");
        y = input.nextInt();

        hold = x;
        x = y;
        y = hold;

        System.out.println("New X = " + x);
        System.out.println("New Y = " + y);

        input.close();
    }
}

