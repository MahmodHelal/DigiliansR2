package Session03;

public class MethodsAndArrays {
    public static void main(String[] args) {
    /*    // Array Syntax
        // DataType[] arrayName = new DataType[Size];
        // DatType[] arrayName = {values};
         int num1 = 10;
         int num2 = 20;
         int num3 = 30;
         int num4 = 40;
         int num5 = 50;
//         int[] numbers = {10,20,30,40,50};
         String[] names = new String[5];
         int[] numbers2 = new int [5];

*/
        /*        System.out.println(numbers[0]);
        System.out.println(numbers[numbers.length-1]);
        System.out.println(numbers[numbers.length]);
        System.out.println(numbers[10]);
        System.out.println(names[0]);
        System.out.println(names[3]);
        System.out.println(names[8]);*/
        /*


*/
        /*        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
        System.out.println(numbers[4]);*/
        /*
        int[] numbers = {10,20,30,40,50};
        for (int i =0 ; i <= numbers.length-1 ; i++){
            System.out.println(numbers[i]);
                }

        numbers[0] = 98;
        numbers[1] = 980;
        System.out.println("**********");
        for (int i =0 ; i <= numbers.length-1 ; i++){
            System.out.println(numbers[i]);
        }*/
        // DataType[][] arrayName = new DataType[rows][columns];
/*        String[][] names = new String[2][3];
        // DataType[][] arrayName = {{values1}, {values2}};
        int[][] matrix = new int[2][3];
        matrix[0][0] = 1;
        matrix[0][1] = 2;
        matrix[0][2] = 3;
        matrix[1][0] = 4;
        matrix[1][1] = 5;
        matrix[1][2] = 6;
        int[][] matrix2 = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(matrix2[0][0]);
        System.out.println(matrix2[0][1]);
        System.out.println(matrix2[0][2]);
        System.out.println(matrix2[1][0]);
        System.out.println(matrix2[1][1]);
        System.out.println(matrix2[1][2]);
        System.out.println(matrix2[2][0]);
        System.out.println(matrix2[2][1]);
        System.out.println(matrix2[2][2]);*/


/*        int[][] arr = {{10,20,30},{40,50,60},{70,80,90}};

        for (int i = 0; i<arr.length ; i++){

            for (int j =0; j < arr[i].length ; j++){
                System.out.println(arr[i][j]);
            }

        }*/

        // syntax method
        // accessModifier staticOrNot returnType methodName(parameters) {
        //     // code
        //     return value;
        // }
/*        String name = "John";
        greeting();
        String name2 = "Jane";
        greeting();
        String name3 = "Bob";
        greeting();
        String name4 = "Alice";
        greeting();
        String name5 = "Charlie";
        greeting();*/
        String name = "Ali";
        int age = 30;
//        greeting(name , age);
        calc(10,0,'/');
    }
    public static void greeting(String name2, int age){
        System.out.println("Hello " + name2);
        System.out.println("your age is "+ age);
        System.out.println(" Ur Welcome");
        System.out.println("Can I help you?");
    }
    protected static void calc(int num1, int num2, char symbol){
        switch (symbol){
            case '+':
                System.out.println(num1 + num2);
            break;
            case '-':
                System.out.println(num1 - num2);
            break;
            case '*':
                System.out.println(num1 * num2);
            break;
            case '/':
                System.out.println(num1 / num2);
            break;
            default:
                System.out.println("Invalid operator");
            break;
        }

    }




}
