package patterns.behavioral.templateMethod;

public class WorldOfWarcraftLoader extends BaseGameLoader{
    @Override
    public byte[] loadLocalData() {
        System.out.println("Loading local WoW files...");
        return new byte[0];
    }

    @Override
    public void createObjects(byte[] data) {
        System.out.println("Creating WoW objects...");
    }

    @Override
    public void downloadAdditionalFiles() {
        System.out.println("Downloading WoW sounds...");
    }

    @Override
    public void initializeProfiles() {
        System.out.println("Loading WoW profiles...");
    }
}
