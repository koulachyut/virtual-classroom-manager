package command;
import exception.InvalidCommandArgsException;
import model.Classroom;
import service.IClassroomManager;
public class ListAssignmentsCommand implements Command {
    private final IClassroomManager manager;
    public ListAssignmentsCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length != 1) throw new InvalidCommandArgsException("Usage: list_assignments <ClassName>");
        Classroom c = manager.findClassroom(args[0]);
        if (c == null) throw new InvalidCommandArgsException("Classroom '" + args[0] + "' not found.");
        if (c.getScheduledAssignments().isEmpty()) System.out.println("No assignments for " + args[0] + ".");
        else c.getScheduledAssignments().stream().sorted().forEach(details -> System.out.println("- " + details));
    }
}
