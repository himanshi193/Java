package DataTypes;
import java.util.Scanner;

public class CalculatePercentage {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 5 subjects:");

        int sub1 = sc.nextInt();
        int sub2 = sc.nextInt();
        int sub3 = sc.nextInt();
        int sub4 = sc.nextInt();
        int sub5 = sc.nextInt();

        int total = sub1+sub2+sub3+sub4+sub5;

        double Percentage = (total / 500.0) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + Percentage + "%");

        sc.close();

    }
}
