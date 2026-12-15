package Session01;

import java.util.Scanner;

public class Inputs {



    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("please enter your name : ");
        String name = input.nextLine();
        System.out.println("Hello "+ name);
        System.out.println("Please enter your age : ");
        int age = input.nextInt();
        System.out.println("Your age is "+ age);
        System.out.println("please enter your salary");
        double salary = input.nextDouble();
        System.out.println("Your salary is "+ salary);
        System.out.println("please enter your gpa");
        char gpa = input.next().charAt(0);



    }
}
