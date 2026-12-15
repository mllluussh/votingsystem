public class Candidate {
    private int id;
    private String name;
    private int votes;

    public Candidate(int id, String name) {
        this(id, name, 0);
    }

    public Candidate(int id, String name, int votes) {
        setId(id);
        setName(name);
        setVotes(votes);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public int getVotes() {
        return votes;
    }

    public void setVotes(int votes) {
        if (votes >= 0) {
            this.votes = votes;
        }
    }

    public void addVote() {
        votes++;
    }

    public void showInfo() {
        System.out.println("ID: " + id + " | Name: " + name
                + " | Votes: " + votes);
    }
}
