package patterns.behavioral.templateMethod;

public class DiabloLoader extends BaseGameLoader{
    @Override
    public byte[] loadLocalData() {
        System.out.println("Loading Diablo files...");
        return new byte[0];
    }

    @Override
    public void createObjects(byte[] data) {
        System.out.println("Creating Diablo objects...");
    }

    @Override
    public void downloadAdditionalFiles() {
        System.out.println("Downloading Diablo sounds...");
    }

    @Override
    public void initializeProfiles() {
        System.out.println("Loading Diablo profiles...");
    }

}
