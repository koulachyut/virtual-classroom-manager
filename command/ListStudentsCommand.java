package command;
import exception.InvalidCommandArgsException;
import model.Classroom;
import service.IClassroomManager;
public class ListStudentsCommand implements Command {
    private final IClassroomManager manager;
    public ListStudentsCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length != 1) throw new InvalidCommandArgsException("Usage: list_students <ClassName>");
        Classroom c = manager.findClassroom(args[0]);
        if (c == null) throw new InvalidCommandArgsException("Classroom '" + args[0] + "' not found.");
        if (c.getStudents().isEmpty()) System.out.println("No students in " + args[0] + ".");
        else c.getStudents().keySet().stream().sorted().forEach(id -> System.out.println("- " + id));
    }
}
