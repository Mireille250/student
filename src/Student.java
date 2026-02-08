public class Student {
    private int id;
    private String name;
    private int age;
    private int score;

    public Student(int id, String name, int age, int score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String toString() {
        return id + ", " + name + ", Age: " + age + ", Score: " + score;
    }

    public String toFileFormat() {
        return id + "," + name + "," + age + "," + score;
    }
}
