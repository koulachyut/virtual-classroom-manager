package controller;

import command.*;
import exception.VirtualClassroomException;
import service.IClassroomManager;
import util.Logger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CommandProcessor {
    private final Map<String, Command> commands = new HashMap<>();
    private final Logger logger = Logger.getInstance();

    public CommandProcessor(IClassroomManager manager) {
        commands.put("add_classroom", new AddClassroomCommand(manager));
        commands.put("add_student", new AddStudentCommand(manager));
        commands.put("schedule_assignment", new ScheduleAssignmentCommand(manager));
        commands.put("submit_assignment", new SubmitAssignmentCommand(manager));
        commands.put("list_classrooms", new ListClassroomsCommand(manager));
        commands.put("list_students", new ListStudentsCommand(manager));
        commands.put("list_assignments", new ListAssignmentsCommand(manager));
        commands.put("help", new HelpCommand(commands.keySet()));
    }

    public void process(String inputLine) {
        String[] parts = inputLine.trim().split("\s+", 2);
        String commandName = parts[0].toLowerCase();
        String[] args = parts.length > 1 ? parts[1].split("\s+") : new String[0];
        
        Command command = commands.get(commandName);

        if (command == null) {
            System.err.println("Error: Unknown command. Type 'help'.");
            logger.log("Received unknown command: " + commandName);
            return;
        }

        try {
            command.execute(args);
        } catch (VirtualClassroomException e) {
            System.err.println("Error: " + e.getMessage());
            logger.log("Error executing command '" + commandName + "': " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected internal error occurred. See logs for details.");
            logger.log("FATAL: Unexpected error on command '" + commandName + "': " + e);
        }
    }
}
