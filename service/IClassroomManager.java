package service;

import model.Classroom;
import java.util.Collection;

public interface IClassroomManager {
    void addClassroom(String className);
    void addStudent(String studentId, String className);
    void scheduleAssignment(String className, String assignmentDetails);
    void submitAssignment(String studentId, String className, String assignmentDetails);
    Classroom findClassroom(String className);
    Collection<Classroom> getAllClassrooms();
}
