package patterns.structural.decorator;

public class Main {
    public static void main(String[] args) {

        INotifier notifyAll = new FacebookDecorator(new WhatsAppDecorator(new Notifier("decorator")));
        notifyAll.send("Like and Subscribe!!!");

        System.out.println("==========================================");

        INotifier notifyFbMail = new FacebookDecorator(new Notifier("decorator"));
        notifyFbMail.send("Like and Subscribe!!!");

    }
}
