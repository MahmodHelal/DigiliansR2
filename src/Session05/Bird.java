package Session05;

public class Bird extends Animal implements Flyable{

    public Bird(int age, String name) {
        super(age, name);
    }

    @Override
    public void makeSound() {

    }



    public void fly(){
        System.out.println(name + " is flying");
    }
}
