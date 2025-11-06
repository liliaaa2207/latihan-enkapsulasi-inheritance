package enkapsulasi1;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Student> members;

    public Team() {
        this.members = new ArrayList<>();
    }

    public void addMember(Student s) {
        if (s == null) {
            throw new IllegalArgumentException("Anggota tidak boleh null!");
        }
        members.add(s);
    }

    public List<Student> getMembers() {
        // Mengembalikan salinan agar list internal tidak bisa diubah dari luar
        return new ArrayList<>(members);
    }

    @Override
    public String toString() {
        return "Team{members=" + members + "}";
    }
}