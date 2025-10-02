package model;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Classroom {
    private final String name;
    private final Map<String, Student> students = new HashMap<>();
    private final Set<String> scheduledAssignments = new HashSet<>();

    public Classroom(String name) { this.name = name; }
    public String getName() { return name; }
    public void addStudent(Student student) { students.put(student.getStudentId(), student); }
    public Student getStudent(String studentId) { return students.get(studentId); }
    public Map<String, Student> getStudents() { return Collections.unmodifiableMap(students); }
    public void scheduleAssignment(String details) { scheduledAssignments.add(details.toLowerCase()); }
    public boolean isAssignmentScheduled(String details) { return scheduledAssignments.contains(details.toLowerCase()); }
    public Set<String> getScheduledAssignments() { return Collections.unmodifiableSet(scheduledAssignments); }
}
