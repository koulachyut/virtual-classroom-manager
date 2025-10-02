package command;
import exception.InvalidCommandArgsException;
import service.IClassroomManager;
import java.util.Arrays;
public class ScheduleAssignmentCommand implements Command {
    private final IClassroomManager manager;
    public ScheduleAssignmentCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (args.length < 2) throw new InvalidCommandArgsException("Usage: schedule_assignment <ClassName> <Details...>");
        String details = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        manager.scheduleAssignment(args[0], details);
        System.out.println("Assignment for " + args[0] + " has been scheduled.");
    }
}
