package Session02;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {

/*        System.out.println(1);
        System.out.println(2);
        System.out.println(3);
        System.out.println(4);
        System.out.println(5);*/
 // syntax
        // for (initialization; condition; update) {
        //     // code to be executed
        // }
/* for (int i = 1; i <= 5 ; i++){
     System.out.println(i);
 }*/

        // 5
        // 4
        // 3
        // 2
        // 1
/*        for (int i = 5; i >= 1; i--){
            System.out.println(i);
        }*/
       /* Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a range : ");
        int range = scanner.nextInt();

        for (int i = 0; i <= range; i++){
            if (i % 2 == 0){
                System.out.println("the number : "+ i + " is even");
            }
        }
 // i = i + 2 -> i+=2
        for (int i = 0; i <= range; i+=2){
                System.out.println("the number : "+ i + " is even");
        }

        for (int i = 0 ; i<=3 ; i++){
            System.out.println(i);
        }*/

/*        int balance = 0;
        int days = scanner.nextInt();
        for (int i = 1; i<= days; i++ ){
//            balance = balance + 25;
            balance+=25;
            System.out.println("Day "+ i+ " balance: "+ balance);
        }




        for (int i = 1; i<=3 ; i++){
            System.out.println(i);
        }

        for (int i = 1; i<=3 ; ++i){
            System.out.println(i);
        }*/



        // ask user for entering a count of numbers
        // ask user for entering each number
        // print sum of them
        // print the biggest one
        // print the smallest one

        /*
        Scanner input = new Scanner(System.in);
        System.out.println("please enter a range of numbers");
        int range = input.nextInt();
        int sum = 0;
        int max = 0;
        int min = 999999999;
        for (int i =1; i <= range ; i++){
            System.out.println("please enter the number "+ i +" : ");
            int num = input.nextInt();
            sum = sum + num;
            if (num > max){
                max = num;
            }
            if (num < min){
                min = num;
            }
        }
        System.out.println(sum);
        System.out.println(max);
        System.out.println(min);*/

        // 1 x 5 = 5
        // 2 x 5 = 10
        // 3 x 5 = 15
        //...
        // 11 x 5 = 55
        // 12 x 5 = 60

/*
int mul = 5;
for (int i = 1 ; i<=12 ; i++){
//    System.out.println(i*5);
    System.out.println(i +" x "+ mul+" = "+ (i * mul) );
}
*/

// while(condition){
// block of code }
       /* int remaining = 12;
        int counter = 0;
while (remaining >= 5){
    remaining-=5;
    counter++;
}
        System.out.println(remaining);
        System.out.println(counter);
        for (int i =5; i>= 1; i--){
            System.out.println(i);
        }
        int j = 5;
        while (j>= 1){
            System.out.println(j);
        j--;
        }
*/


//        for (int i =1; i<= 5; i++){
//            System.out.println(i);
//        }
////        System.out.println(i);
//
//        for (int i =1; i<= 5; i++){
//            System.out.println(i);
//        }
////        System.out.println(i);
//
//        int j = 1;
//        while (j<= 5){
//            System.out.println(j);
//            j++;
//        }
//
//        int i =1;
//        for (; i<= 5; ){
//            System.out.println(i);
//            i++;
//        }
//

// do while
      /*  int counter = 0;
        int num = 0;
        do {
            System.out.println(num);
            counter++;
        }while (num != 0);

        while(num != 0){
            System.out.println(num);
            counter++;
        }

        System.out.println(counter);
*/

/*

        for (int mul =1 ; mul <= 12; mul++){

            for (int i = 1 ; i<=12 ; i++){

                System.out.println(i +" x "+ mul+" = "+ (i * mul) );

            }
            System.out.println();

        }*/

        /*

         * * * * *
         * * * * *
         * * * * *
         * * * * *

         * */

/*for (int j = 1 ; j <= 5; j++){
    for (int i = 1 ; i <= j; i++){
        System.out.print("* ");
    }
    System.out.println();
}*/




        for (int i =0 ; i<= 50000000; i++){
            if (i == 1){
                continue;
            }
            if (i == 3){
                break;
            }
            System.out.println(i);

        }

    }
}
