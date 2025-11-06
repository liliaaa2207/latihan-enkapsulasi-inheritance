package enkapsulasi;

public class Student2 {
    private String name;
    private int score;

    // Constructor
    public Student2(String name, int score) {
        this.name = name;
        // Pastikan nilai awal valid (0–100)
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100!");
        }
        this.score = score;
    }

    // Getter untuk name
    public String getName() {
        return name;
    }

    // Getter untuk score
    public int getScore() {
        return score;
    }

    // Setter untuk name
    public void setName(String name) {
        this.name = name;
    }

    // Setter untuk score (dengan validasi)
    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100!");
        }
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', score=" + score + "}";
    }
}