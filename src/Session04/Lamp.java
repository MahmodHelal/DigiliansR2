package Session04;

public class Lamp {
    boolean isOn;

    public void turnOn(){
        isOn = true;
    }

    public void turnOff(){
        isOn = false;
    }


    public void displayStatus(){
/*        if (isOn ){
            System.out.println("Lamp is on");
        }else {
            System.out.println("Lamp is off");
        }*/
/*        String status =isOn ? "on" : "off";
        System.out.println("Lamp is " + status);*/
        System.out.println("Lamp is "+ (isOn ? "on" : "off"));
    }
}
