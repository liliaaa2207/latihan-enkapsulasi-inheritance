package enkapsulasi1;

public class Main {
    public static void main(String[] args) {
        // --- Student Demo ---
        Student s1 = new Student("Budi", 85);
        System.out.println(s1);
        s1.addScore(10);
        System.out.println("Setelah addScore(10): " + s1);
        s1.reduceScore(5);
        System.out.println("Setelah reduceScore(5): " + s1);

        // --- Team Demo ---
        Team team = new Team();
        team.addMember(new Student("Ani", 90));
        team.addMember(new Student("Candra", 75));
        System.out.println("\nDaftar tim: " + team);

        // --- ImmutableStudent Demo ---
        ImmutableStudent is1 = new ImmutableStudent("Dewi", 80);
        System.out.println("\nImmutableStudent awal: " + is1);
        ImmutableStudent is2 = is1.withAddedScore(15);
        System.out.println("Setelah withAddedScore(15): " + is2);
        System.out.println("Objek lama tetap: " + is1); // tetap 80
    }
}