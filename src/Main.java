//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        manager.loadFromFile();

        try {
            System.out.println("All Students:");
            manager.displayStudents();

            System.out.println("Highest Score:");
            System.out.println(manager.highestScore());

            System.out.println("Lowest Score:");
            System.out.println(manager.lowestScore());

            System.out.println("Average Score: " + manager.averageScore());

            System.out.println("Passed Students:");
            manager.passedStudents();

            System.out.println("Failed Students:");
            manager.failedStudents();

            System.out.println("Add new student:");
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();

            System.out.print("Score: ");
            int score = sc.nextInt();

            manager.addStudent(new Student(id, name, age, score));

            System.out.print("Enter ID to update score: ");
            int updateId = sc.nextInt();

            System.out.print("New Score: ");
            int newScore = sc.nextInt();

            manager.updateScore(updateId, newScore);

            manager.saveToFile();
            System.out.println("Data saved successfully.");

        } catch (Exception e) {
            System.out.println("Invalid user input");
        } finally {
            sc.close();
        }
    }
}