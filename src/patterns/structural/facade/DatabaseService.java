package patterns.structural.facade;

public class DatabaseService {
    public User getUser(String userId) {
        return new User("A1", "vika", 1000, "USD", "123456LNS");
    }
}
