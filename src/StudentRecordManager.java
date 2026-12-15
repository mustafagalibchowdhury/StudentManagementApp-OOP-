public class StudentRecordManager {
    private String studentRecords = "";
    private int studentCount = 0;
    private double totalCgpa = 0.0;

    public void addStudentRecord(String id, String name, String dept, double cgpa) {
        studentCount++;
        totalCgpa += cgpa;
        studentRecords += "ID: " + id + " | " + name + " (" + dept + ") - CGPA: " + cgpa + "\n";
    }

    public String getAllRecords() {
        return studentRecords;
    }

    public boolean hasRecords() {
        return !studentRecords.isEmpty();
    }

    public String searchById(String queryId) {
        String[] lines = studentRecords.split("\n");
        StringBuilder matched = new StringBuilder();

        for (String line : lines) {
            if (line.toLowerCase().contains("id: " + queryId.toLowerCase() + " |")) {
                matched.append(line).append("\n");
            }
        }
        return matched.toString();
    }

    public int countMatches(String queryId) {
        String[] lines = studentRecords.split("\n");
        int count = 0;

        for (String line : lines) {
            if (line.toLowerCase().contains("id: " + queryId.toLowerCase() + " |")) {
                count++;
            }
        }
        return count;
    }

    public String getSummaryText() {
        double avgCgpa = (studentCount == 0) ? 0.0 : (totalCgpa / studentCount);
        return String.format("Total Students: %d | Average CGPA: %.2f", studentCount, avgCgpa);
    }

    public void clearAllRecords() {
        studentRecords = "";
        studentCount = 0;
        totalCgpa = 0.0;
    }
}
