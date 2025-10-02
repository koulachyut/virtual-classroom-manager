import controller.CommandProcessor;
import service.IClassroomManager;
import service.VirtualClassroomManager;
import util.Logger;

import java.util.Scanner;

public class Main {
    private static volatile boolean running = true;

    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Application starting up...");

        IClassroomManager manager = new VirtualClassroomManager();
        CommandProcessor commandProcessor = new CommandProcessor(manager);

        System.out.println("--- Virtual Classroom Manager (Simple) ---");
        System.out.println("Type 'help' to see available commands or 'exit' to quit.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (running) {
                System.out.print("> ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    continue;
                }
                if ("exit".equalsIgnoreCase(input)) {
                    running = false;
                    continue;
                }
                commandProcessor.process(input);
            }
        }
        System.out.println("Thank you for using the Virtual Classroom Manager!");
        logger.log("Application terminated.");
    }
}