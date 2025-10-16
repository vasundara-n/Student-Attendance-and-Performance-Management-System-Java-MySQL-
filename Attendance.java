import java.util.HashMap;

public class Attendance {
    private HashMap<Integer, Integer> attendanceMap;

    public Attendance() {
        attendanceMap = new HashMap<>();
    }

    // Record attendance for a student
    public void markAttendance(int studentId) {
        attendanceMap.put(studentId, attendanceMap.getOrDefault(studentId, 0) + 1);
    }

    // Get attendance count
    public int getAttendance(int studentId) {
        return attendanceMap.getOrDefault(studentId, 0);
    }
}
