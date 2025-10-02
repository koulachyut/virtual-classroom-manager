package command;
import java.util.Set;
public class HelpCommand implements Command {
    private final Set<String> commandNames;
    public HelpCommand(Set<String> names) { this.commandNames = names; }
    @Override
    public void execute(String[] args) {
        System.out.println("Available commands:");
        commandNames.stream().sorted().forEach(name -> System.out.println("- " + name));
        System.out.println("- exit");
    }
}
