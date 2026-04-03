import java.util.HashMap;
import java.util.Map;

public class Grades {
    public static void main(String[] args) {
        Map<String, Double> studentGpa = new HashMap<>();
        studentGpa.put("Nargiz", 4.0);
        studentGpa.put("Rauf", 3.95);
        studentGpa.put("Nazrin", 3.74);
        studentGpa.put("Ali", 3.9);
        studentGpa.put("Nihan", 3.8);
        double maxGpa = Double.MIN_VALUE;
        for (double gpa : studentGpa.values()) {
            if (gpa > maxGpa) {
                maxGpa = gpa;
            }
        }
        System.out.println("Student(s) with highest GPA: ");
        for (Map.Entry<String, Double> entry : studentGpa.entrySet()) {
            if (entry.getValue() == maxGpa) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
        double sum = 0;
        for (double gpa : studentGpa.values()) {
            sum += gpa;
        }
        double average = sum / studentGpa.size();
        System.out.println("Average GPA: " + average);
        int count = 0;
        for (double gpa : studentGpa.values()) {
            if (gpa < average) {
                count++;
            }
        }
        System.out.println("Number of students with GPA less than average: " + count);
    }
}