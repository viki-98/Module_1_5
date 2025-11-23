package patterns.behavioral.command;

public record SwitchLightsCommand(Light light) implements Command{
    @Override
    public void execute() {

    }
}
