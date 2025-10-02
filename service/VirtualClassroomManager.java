package service;

import exception.*;
import model.Classroom;
import model.Student;
import util.Logger;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class VirtualClassroomManager implements IClassroomManager {
    private final Map<String, Classroom> classrooms = new ConcurrentHashMap<>();
    private final Logger logger = Logger.getInstance();

    @Override
    public void addClassroom(String name) {
        classrooms.computeIfAbsent(name.toLowerCase(), k -> {
            logger.log("Created classroom: " + name);
            return new Classroom(name);
        });
    }

    @Override
    public void addStudent(String studentId, String className) {
        Classroom c = findClassroomOrThrow(className);
        if (c.getStudent(studentId) != null) throw new StudentAlreadyEnrolledException("Student '" + studentId + "' already in " + className);
        c.addStudent(new Student(studentId));
        logger.log("Added student '" + studentId + "' to " + className);
    }

    @Override
    public void scheduleAssignment(String className, String details) {
        findClassroomOrThrow(className).scheduleAssignment(details);
        logger.log("Scheduled assignment for " + className);
    }

    @Override
    public void submitAssignment(String studentId, String className, String details) {
        Classroom c = findClassroomOrThrow(className);
        Student s = c.getStudent(studentId);
        if (s == null) throw new StudentNotFoundException("Student '" + studentId + "' not found in " + className);
        if (!c.isAssignmentScheduled(details)) throw new AssignmentNotScheduledException("Assignment '" + details + "' not scheduled for " + className);
        s.submitAssignment(details);
        logger.log("Submitted assignment for student '" + studentId + "' in " + className);
    }

    @Override
    public Classroom findClassroom(String name) { return classrooms.get(name.toLowerCase()); }
    @Override
    public Collection<Classroom> getAllClassrooms() { return Collections.unmodifiableCollection(classrooms.values()); }
    
    private Classroom findClassroomOrThrow(String name) {
        Classroom c = findClassroom(name);
        if (c == null) throw new ClassroomNotFoundException("Classroom '" + name + "' not found.");
        return c;
    }
}
