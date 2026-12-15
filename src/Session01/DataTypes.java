package Session01;

import java.util.Scanner;

public class DataTypes {

//psvm
//main

    public static void main(String[] args) {

        System.out.print("Hello Digilians \n");

        System.out.println("my fsv color id orange");

        System.out.print("My name is Helal");

        System.out.print("my age is 300");




        //Data Types
        //byte -> 1byte - -128 to 127
        byte byteVar ; // -> declaration
        byteVar = 10; // -> initialization
        byte byteVar2 = 20; // -> declaration and initialization
        //short -> 2bytes - -32,768 to 32,767
        short shortVar ; // -> declaration
        shortVar = 100; // -> initialization
        short shortVar2 = 200; // -> declaration and initialization
        //int -> 4bytes - -2,147,483,648 to 2,147,483,647
        int intVar ; // -> declaration
        intVar = 1000; // -> initialization
        int intVar2 = 2000; // -> declaration and initialization
        //long -> 8bytes - -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
        long longVar ; // -> declaration
        longVar = 10000; // -> initialization
        long longVar2 = 200000999999999L; // -> declaration and initialization
        //float -> 4bytes - 3.4028235E38 to 1.40239846E-45
        //double -> 8bytes - 1.7976931348623157E308 to 4.9E-324
        //char -> 2bytes - 0 to 65,535
        //boolean -> 1bit - true or false

        double x = 11111111111111.2323;
        float y = 123.12f;
        // dataType nameOfVariable = value; -> declaration and initialization
        // dataType nameOfVariable; -> declaration
        // nameOfVariable = value; -> initialization

//        int x = 10;
        boolean result = x % 2 == 0;
/*//        the number x is even ? true
        *//**//*
        System.out.println("the number x is even ? result");
        System.out.println(x);
        System.out.println(result);
        x= 13 ;
        result = x % 2 == 0;*/
        System.out.println("the number "+ x +" is even ? "+ result);


        String storeId = "0017";
        int stock = 40;
        char shelf = 'B';
        double weight = 1.25;
        boolean readyForShipping = false;
        stock = 35;
        /*
        store ID -> 0017 , stock 40 , Shelf B,
         weight 1.25 kg, and ready-for-shipping -> false in suitable variables
         then update stock to 35 and print a formatted message like:
         "Store 0017: 35 units available at Shelf B, weight: 1.25 kg, ready for shipping: false"
*/
        System.out.println("Store "+storeId+": "+stock+" units available at Shelf "+shelf+", weight: "+
               weight+" kg, ready for shipping: "+readyForShipping);

// there are 29 devices in the store, each box holds 6 devices. calculate the full boxes and leftovers

        int fullDevices = 29;
        int boxCapacity = 6;
        int fullBoxes = fullDevices / boxCapacity;
        int leftovers = fullDevices -(fullBoxes * boxCapacity);

        System.out.println("Full boxes: "+fullBoxes+", Leftovers: "+leftovers);






        String name1 = "Helal";
        String name2 = new String("Helal");
        String name3 = new String("Helal");
        String name4 = "Helal";
        int age = 300;
        int age2 = 300;


        System.out.println(age == age2);
        System.out.println(name1 == name2);
        System.out.println(name1 == name3);
        System.out.println(name1 == name4);
        System.out.println(name1.equals(name2));













    }

}
