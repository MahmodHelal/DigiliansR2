package Session05;

public interface Flyable {
   int z = 10;
     void makeSound();
     default boolean hasPassengers(){
         return false;
     }

    default void eat(){
        System.out.println(" is eating");
    }

}
