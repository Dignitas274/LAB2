import org.w3c.dom.ls.LSOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /*
        System.out.printf("| %-10s | %-10s | %s |%n", "CATEGORY", "NAME", "BITS");
        System.out.printf("| %-10s | %-10s | %04d |%n", "Floating", "double", 64);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Floating", "Float", 32);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Integral", "long", 64);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Integral", "int", 32);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Integral", "char", 16);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Integral", "short", 16);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Integral", "byte", 8);
        System.out.printf("| %-10s | %-10s | %04d |%n", "Boolean", "boolean", 1);
        */
        //PROBLEM 5
        /*
        double side;
        double height;
        double area;
        double volume;

        System.out.print("Enter the side of the Equilateral triangle: ");
        side = scanner.nextDouble();
        System.out.print("Enter the height of the Equilateral triangle: ");
        height = scanner.nextDouble();
        area = Math.sqrt(3)/4*side*side;
        volume = area*height;
        System.out.printf("The are is %.2f%n", area);
        System.out.printf("The volume is %.2f%n", + volume);
        scanner.close();
        */
        //PROBLEM 6
        /*
        double cost;
        double tax;
        double tip;
        double total;

        System.out.print("Cost of the meal: ");
        cost = scanner.nextDouble();
        tax = 0.12*cost;
        tip = 0.18*cost;
        total = cost+tax+tip;
        System.out.printf("Tax amount: %.2f%n", tax);
        System.out.printf("Tip amount: %.2f%n", tip);
        System.out.printf("Total amount: %.2f%n", total);
        scanner.close();
        */
        //PROBLEM 7
        /*
        double distance;
        double miles;
        double price;
        double cost;

        System.out.print("Enter the distance: ");
        distance = scanner.nextDouble();
        System.out.print("Enter miles per gallon: ");
        miles = scanner.nextDouble();
        System.out.print("Enter price per gallon: ");
        price = scanner.nextDouble();
        cost = distance/miles*price;
        System.out.printf("Cost is $%.2f", cost);
        scanner.close();
        */
        //PROBLEM 8
        int number;
        System.out.print("Enter 4 digit number: ");
        number = scanner.nextInt();
        int a = number%10;
        int b = number%100/10;
        int c = number%1000/100;
        int d = number/1000;
        System.out.print(a+b+c+d);
        scanner.close();

    }

}
