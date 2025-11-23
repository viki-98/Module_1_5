package patterns.creational.singleton;

public class Main {
    public static void main(String[] args) {
        System.out.println("Singleton pattern");

        UserCounter counter1 = UserCounter.getInstance();
        counter1.increment();
        System.out.println("Counter1: " + counter1.getCount());

        UserCounter counter2 = UserCounter.getInstance();
        counter2.increment();
        System.out.println("Counter2: " + counter2.getCount());
    }
}
