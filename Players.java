//n no of data  each has three input values no.of sixes no.of fours no.of ones
//216,513

import java.util.Scanner;

class Players {
    public static void main(String[] args) {
        int sum = 0;
        int playerNumber = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no.of players:");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Please Enter the players greater than 0");
        } else {
            while (n > 0) {
                System.out.println("Enter the no.of sixes of the player " + playerNumber + ":");
                int sixes = sc.nextInt();
                System.out.println("Enter the no.of fours of  the player " + playerNumber + ":");
                int fours = sc.nextInt();
                System.out.println("Enter the no.of ones of the player " + playerNumber + ":");
                int ones = sc.nextInt();

                if (sixes < 0 || fours < 0 || ones < 0) {
                    System.out.println("Please Enter valid runs");
                    return;
                }
                sum += (sixes * 6) + (fours * 4) + (ones);
                n--;
                playerNumber++;
            }
            System.out.println(sum);
        }

    }
}
