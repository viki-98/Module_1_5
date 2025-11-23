package patterns.creational.abstractFactory;

public class ClassicRestaurant extends Restaurant{
    @Override
    public Burger createBurger() {
        return new ClassicBurger();
    }

    @Override
    public Pizza createPizza() {
        return new ClassicPizza();
    }
}
