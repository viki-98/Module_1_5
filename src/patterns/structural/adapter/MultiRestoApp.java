package patterns.structural.adapter;

public class MultiRestoApp implements IMultiRestoApp{
    @Override
    public void displayMenus(XmlData xmlData) {
        System.out.println("Displaying Menus using XML data...");
    }

    @Override
    public void displayRecommendations(XmlData xmlData) {
        System.out.println("Displaying Recommendations using XML data...");
    }

}
