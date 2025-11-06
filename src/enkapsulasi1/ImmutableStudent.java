package enkapsulasi1;

public final class ImmutableStudent {
    private final String name;
    private final int score;

    public ImmutableStudent(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100!");
        }
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Membuat objek baru jika ingin menambah nilai
    public ImmutableStudent withAddedScore(int delta) {
        int newScore = score + delta;
        if (newScore > 100 || newScore < 0) {
            throw new IllegalArgumentException("Nilai hasil perubahan tidak valid!");
        }
        // Kembalikan objek baru
        return new ImmutableStudent(name, newScore);
    }

    @Override
    public String toString() {
        return "ImmutableStudent{name='" + name + "', score=" + score + "}";
    }
}