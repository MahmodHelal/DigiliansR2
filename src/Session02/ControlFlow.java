package Session02;

import java.util.Scanner;

public class ControlFlow {
    public static void main(String[] args) {
/*        int temp = 20;
        if (temp >= 45){
            System.out.println("alarm");
        }*/


/*


        int age = 50;
        if (age >= 18){
            System.out.println("eligible for voting");
        }
else
        {System.out.println("not eligible");}

*/

/*

int balance = 6000;

if (balance >= 500){
    System.out.println("silver from if");
}
if (balance >= 1000){
    System.out.println("gold from if");
}


        if (balance>= 1000){
            System.out.println("gold from if else if");
        } else if (balance >= 500) {
            System.out.println("silver from if else if");
        }*/
//
//
//int grade = 75;
//if (grade >= 60){
//    System.out.println("D");
//} else if (grade >= 80) {
//    System.out.println("B");
//} else if (grade >= 70) {
//    System.out.println("C");
//} else if (grade >= 90) {
//    System.out.println("A");
//}
//    }
//}

// switch (exp){
// case 1:
// block of code
// break;
// case 2:
// block of code
// break;
// }

/*
        int floor = 5;
        switch (floor){
            case 1:
                System.out.println("Reception");
                break;
            case 2:
                System.out.println("HR");
            case 3:
                System.out.println("IT");
                break;
            default:
                System.out.println("Invalid floor");
        }
        */


        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter first Char");
        char firstChar = scanner.next().toUpperCase().charAt(0);
        switch (firstChar){
            case 'M','m':
                System.out.println("Monday");
                break;
            case 'F':
                System.out.println("Friday");
                break;
            case 'S':
                System.out.println("Please enter second char");
                char secondChar = scanner.next().toLowerCase().charAt(0);
                if (secondChar == 'u'){
                    System.out.println("Sunday");
                } else if (secondChar == 'a') {
                    System.out.println("Saturday");
                }else {
                    System.out.println("Invalid second char");
                }
                break;
            case 'T':
                System.out.println("Please enter second char");
                char secondChar2 = scanner.next().toLowerCase().charAt(0);
                if (secondChar2 == 'h'){
                    System.out.println("Thursday");
                } else if (secondChar2 == 'u') {
                    System.out.println("Tuesday");
                } else {
                    System.out.println("Invalid second char");
                }
                break;
            default:
                System.out.println("Invalid first char");
        }










    }}












