package command;
import exception.InvalidCommandArgsException;
import service.IClassroomManager;
public class AddClassroomCommand implements Command {
    private final IClassroomManager manager;
    public AddClassroomCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length != 1) throw new InvalidCommandArgsException("Usage: add_classroom <ClassName>");
        manager.addClassroom(args[0]);
        System.out.println("Classroom " + args[0] + " has been created.");
    }
}
