package Session05;

public abstract class Animal {
    int age;
    String name;


    int x = 10;
    static int y = 10;
    final static int z = 10;
    String type;

    public Animal(int age, String name) {
        this.age = age;
        this.name = name;
    }


    abstract public void makeSound();

    void sleep(){
        System.out.println(name + " is sleeping");
    }

    void walk(){
        System.out.println(name + " is walking");
    }




}
