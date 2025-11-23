package patterns.behavioral.observer;

public class Main {
    public static void main(String[] args) {

        Store store = new Store();
        store.getService().subscribe(Event.NEW_ITEM, new EmailMsgListener("gcjhgcjv@gmail.com"));
        store.getService().subscribe(Event.SALE, new EmailMsgListener("hvkhjh.com"));
        store.getService().subscribe(Event.SALE, new EmailMsgListener("bfdxbfds.com"));
        store.getService().subscribe(Event.NEW_ITEM, new MobileAppListener("bdfzbzbdzb"));

        store.newItemPromotion();

        System.out.println("==========================================");

        store.salePromotion();

        System.out.println("==========================================");

        store.getService().unsubscribe(Event.SALE, new EmailMsgListener("bfdzb.com"));
        store.salePromotion();

    }

}
