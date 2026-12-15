public class Voter extends User {
    private boolean hasVoted;

    public Voter(int id, String name) {
        super(id, name);
        this.hasVoted = false;
    }

    public boolean getHasVoted() {
        return hasVoted;
    }

    public boolean vote() {
        if (hasVoted) {
            return false;
        }

        hasVoted = true;
        return true;
    }

    @Override
    public String getRole() {
        return "Voter";
    }
}
