package Session05;

public class Airplane extends Vehicle  implements Flyable{

    @Override
    void start() {

    }

    @Override
    void stop() {

    }
    public void fly(){
        System.out.println(name + " is flying");
    }

    @Override
    public void makeSound() {
    /*    z = 20;
        System.out.println(z);*/
    }

    @Override
    public boolean hasPassengers() {
        return false;
    }
}
