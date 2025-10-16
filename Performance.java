import java.util.HashMap;

public class Performance {
    private HashMap<Integer, Integer> marksMap;

    public Performance() {
        marksMap = new HashMap<>();
    }

    // Record marks for a student
    public void addMarks(int studentId, int marks) {
        marksMap.put(studentId, marks);
    }

    // Get marks for a student
    public int getMarks(int studentId) {
        return marksMap.getOrDefault(studentId, 0);
    }

    // Calculate grade
    public String getGrade(int studentId) {
        int marks = getMarks(studentId);
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else return "C";
    }
}
