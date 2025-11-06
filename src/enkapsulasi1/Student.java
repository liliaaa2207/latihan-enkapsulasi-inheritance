package enkapsulasi1;

public class Student {
    private String name;
    private int score;

    // Constructor
    public Student(String name, int score) {
        this.name = name;
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100!");
        }
        this.score = score;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Setter untuk name (boleh diubah)
    public void setName(String name) {
        this.name = name;
    }

    // Tidak ada setScore() — diganti dengan method aman
    public void addScore(int delta) {
        if (delta < 0) throw new IllegalArgumentException("Penambahan tidak boleh negatif!");
        if (score + delta > 100) throw new IllegalArgumentException("Nilai tidak boleh melebihi 100!");
        score += delta;
    }

    public void reduceScore(int delta) {
        if (delta < 0) throw new IllegalArgumentException("Pengurangan tidak boleh negatif!");
        if (score - delta < 0) throw new IllegalArgumentException("Nilai tidak boleh kurang dari 0!");
        score -= delta;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', score=" + score + "}";
    }
}