package patterns.creational.abstractFactory;

public class OrientalBurger implements Burger{
    @Override
    public void prepare() {
        System.out.println("Preparing Oriental Burger...");
    }
}
