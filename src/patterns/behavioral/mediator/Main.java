package patterns.behavioral.mediator;

public class Main {
    public static void main(String[] args) {

        Dialog dialog = new Dialog();
        dialog.enterUsername("hgvj");
        dialog.enterPassword("jlkjlk");

        dialog.simulateLoginClicked();

        dialog.simulateForgotPassClicked();

    }
}
