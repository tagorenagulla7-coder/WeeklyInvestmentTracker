import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

	System.out.println("Enter buying price:");
        double buyingprice = sc.nextDouble();
        int day = 1;
        double closingprice;
        double[] week = new double[7];

        for (int i = 0; i < week.length; i++) {
            System.out.println("enter closing price for day " + day);

            closingprice = sc.nextDouble();
            double earnings = closingprice - buyingprice;

            week[i] = earnings;

            if (earnings > 0) {
                System.out.printf("after day " + day + " you earned %.2f", earnings);
                System.out.println();
            } else if (earnings < 0) {
                System.out.printf("after day " + day + " you lost %.2f", earnings);
                System.out.println();
            } else {
                System.out.println("after day " + day + " you got nothing");
            }

            day = day + 1;
        }

        System.out.println("your weekly earnings:");
        double weeklyEarnings = 0;

        for (int i = 0; i < week.length; i++) {
            System.out.printf("your earning on day " + i + " is $%.2f", week[i]);
            System.out.println();
            weeklyEarnings = weeklyEarnings + week[i];
        }

        System.out.printf("Total earnings $%.2f per share", weeklyEarnings);

        sc.close();
    }
}