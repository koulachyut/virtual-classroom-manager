package command;
import exception.InvalidCommandArgsException;
import service.IClassroomManager;
import java.util.Arrays;
public class SubmitAssignmentCommand implements Command {
    private final IClassroomManager manager;
    public SubmitAssignmentCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length < 3) throw new InvalidCommandArgsException("Usage: submit_assignment <StudentID> <ClassName> <Details...>");
        String details = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        manager.submitAssignment(args[0], args[1], details);
        System.out.println("Assignment submitted by Student " + args[0] + " in " + args[1] + ".");
    }
}
