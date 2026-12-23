package Session04;

public class MobilePhone {
    String model;
    int battery;


   public void charge(){
        if (battery <= 90){
        battery += 10;
        }else {
            System.out.println("Battery is full");
        }
//        battery = battery + 10;
    }


    public void showInfo(){
        System.out.println("Model: " + model + " Battery: " + battery + "%");
    }

}
