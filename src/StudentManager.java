import java.io.*;
import java.util.*;
public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    // 1. Read from file
    public void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean isEmpty = true;

            while ((line = br.readLine()) != null) {
                isEmpty = false;
                try {
                    String[] data = line.split(",");
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    int age = Integer.parseInt(data[2].trim());
                    int score = Integer.parseInt(data[3].trim());

                    students.add(new Student(id, name, age, score));
                } catch (Exception e) {
                    System.out.println("Invalid record skipped: " + line);
                }
            }

            if (isEmpty) {
                throw new RuntimeException("File is empty");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }


    public void displayStudents() {
        students.forEach(System.out::println);
    }

    public Student highestScore() {
        return Collections.max(students, Comparator.comparingInt(Student::getScore));
    }

    public Student lowestScore() {
        return Collections.min(students, Comparator.comparingInt(Student::getScore));
    }

    public double averageScore() {
        int sum = 0;
        for (Student s : students) {
            sum += s.getScore();
        }
        return (double) sum / students.size();
    }

    public void passedStudents() {
        students.stream()
                .filter(s -> s.getScore() >= 60)
                .forEach(System.out::println);
    }


    public void failedStudents() {
        students.stream()
                .filter(s -> s.getScore() < 60)
                .forEach(System.out::println);
    }


    public void addStudent(Student student) {
        students.add(student);
    }

    public void updateScore(int id, int newScore) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setScore(newScore);
                return;
            }
        }
        System.out.println("Student not found");
    }


    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }
    public void sortByScoreDescending(StudentManager manager) {
        students.sort((s1, s2) -> s2.getScore() - s1.getScore());

        System.out.println("Students Sorted by Score (High → Low):");
        manager.displayStudents();

    }

    public void exportFailedStudents() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("failed_students.txt"))) {
            for (Student s : students) {
                if (s.getScore() < 60) {
                    bw.write(s.toFileFormat());
                    bw.newLine();
                }
            }
            System.out.println("Failed students exported successfully.");
        } catch (IOException e) {
            System.out.println("Error exporting failed students.");
        }
    }

}
