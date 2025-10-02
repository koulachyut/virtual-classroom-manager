package command;
import model.Classroom;
import service.IClassroomManager;
public class ListClassroomsCommand implements Command {
    private final IClassroomManager manager;
    public ListClassroomsCommand(IClassroomManager m) { this.manager = m; }
    @Override
    public void execute(String[] args) {
        if (manager.getAllClassrooms().isEmpty()) System.out.println("No classrooms created.");
        else manager.getAllClassrooms().stream().map(Classroom::getName).sorted().forEach(name -> System.out.println("- " + name));
    }
}
