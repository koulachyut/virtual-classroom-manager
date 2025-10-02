package command;
import exception.InvalidCommandArgsException;
import service.IClassroomManager;
public class AddStudentCommand implements Command {
    private final IClassroomManager manager;
    public AddStudentCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length != 2) throw new InvalidCommandArgsException("Usage: add_student <StudentID> <ClassName>");
        manager.addStudent(args[0], args[1]);
        System.out.println("Student " + args[0] + " has been enrolled in " + args[1] + ".");
    }
}
