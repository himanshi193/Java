package DataTypes;

import java.util.Scanner;

public class ConvertKmToMiles {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter distance in Kilometers :  ");
        double km = sc.nextDouble();
        double miles = km * 0.621371;
        System.out.println("Distance in miles = "+miles);

        sc.close();
    }
}
