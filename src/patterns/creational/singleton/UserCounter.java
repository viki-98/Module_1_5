package patterns.creational.singleton;

public class UserCounter {
    private static UserCounter instance;
    private int count = 0;

    private UserCounter() {
        System.out.println("UserCounter created");
    }

    public static synchronized UserCounter getInstance() {
        if (instance == null) {
            instance = new UserCounter();
        }

        return instance;
    }

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
