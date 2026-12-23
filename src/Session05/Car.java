package Session05;

public class Car extends Vehicle {
    int speed;
    String brand;
    String model;
    String year;
    String color;
Engin engin = new Engin();

/*public Car(int numberOfCC, int numberOfCylinders , int horsePower){
    engin = new Engin(numberOfCC , numberOfCylinders , horsePower);

}*/



    static String nameOfCompany = "Changan";


    public void accelerate(){
        System.out.println("Car is accelerating " + (speed +10) );
    }

    public void brake(){
        System.out.println("Car is braking " + (speed -10) );
    }

    public void displayInfo(){
        System.out.println("Car brand: " + brand);
        System.out.println("Car model: " + model);
        System.out.println("Car year: " + year);
        System.out.println("Car color: " + color);
        System.out.println("Car speed: " + speed);
    }

    @Override
    void start() {

    }

    @Override
    void stop() {

    }
}
