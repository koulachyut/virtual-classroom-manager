package model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Student {
    private final String studentId;
    private final Set<String> submittedAssignments = new HashSet<>();

    public Student(String studentId) { this.studentId = studentId; }
    public String getStudentId() { return studentId; }
    public void submitAssignment(String details) { submittedAssignments.add(details.toLowerCase()); }
    public Set<String> getSubmittedAssignments() { return Collections.unmodifiableSet(submittedAssignments); }
}
