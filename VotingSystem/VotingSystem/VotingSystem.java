import java.util.Scanner;

public class VotingSystem {
    private final Scanner scanner;

    private Candidate[] candidates = new Candidate[50];
    private Voter[] voters = new Voter[100];
    private User[] users = new User[101];

    private int candidateCount = 0;
    private int voterCount = 0;
    private int userCount = 0;

    public VotingSystem(Scanner scanner) {
        this.scanner = scanner;

        Admin admin = new Admin(1, "Administrator");
        users[userCount++] = admin;
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                int number = Integer.parseInt(scanner.nextLine());

                if (number >= 0) {
                    return number;
                }

                System.out.println("Number cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readName(String message) {
        while (true) {
            System.out.print(message);
            String name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    private User findUser(int id) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getId() == id) {
                return users[i];
            }
        }
        return null;
    }

    public void registerVoter() {
        if (voterCount >= voters.length || userCount >= users.length) {
            System.out.println("User storage is full.");
            return;
        }

        int id = readInt("Enter voter ID: ");

        if (id == 0 || findUser(id) != null) {
            System.out.println("Invalid or existing ID.");
            return;
        }

        String name = readName("Enter voter name: ");
        Voter voter = new Voter(id, name);

        voters[voterCount++] = voter;
        users[userCount++] = voter;

        System.out.println("Voter registered successfully!");
    }

    public void addCandidate() {
        if (candidateCount >= candidates.length) {
            System.out.println("Candidate list is full.");
            return;
        }

        int id = readInt("Enter candidate ID: ");

        if (id == 0 || findCandidate(id) != null) {
            System.out.println("Invalid or existing ID.");
            return;
        }

        String name = readName("Enter candidate name: ");
        candidates[candidateCount++] = new Candidate(id, name);

        System.out.println("Candidate added successfully!");
    }

    public Candidate findCandidate(int id) {
        for (int i = 0; i < candidateCount; i++) {
            if (candidates[i].getId() == id) {
                return candidates[i];
            }
        }
        return null;
    }

    // Overloaded method: search by candidate name.
    public Candidate findCandidate(String name) {
        if (name == null) {
            return null;
        }

        for (int i = 0; i < candidateCount; i++) {
            if (candidates[i].getName().equalsIgnoreCase(name)) {
                return candidates[i];
            }
        }
        return null;
    }

    public void showCandidates() {
        if (candidateCount == 0) {
            System.out.println("No candidates available.");
            return;
        }

        System.out.println("\\n--- CANDIDATES ---");
        for (int i = 0; i < candidateCount; i++) {
            candidates[i].showInfo();
        }
    }

    public void vote() {
        if (voterCount == 0 || candidateCount == 0) {
            System.out.println("No voters or candidates available.");
            return;
        }

        int voterId = readInt("Enter your voter ID: ");
        Voter voter = null;

        for (int i = 0; i < voterCount; i++) {
            if (voters[i].getId() == voterId) {
                voter = voters[i];
                break;
            }
        }

        if (voter == null) {
            System.out.println("Voter not found.");
            return;
        }

        if (voter.getHasVoted()) {
            System.out.println("You have already voted!");
            return;
        }

        showCandidates();
        int candidateId = readInt("Enter candidate ID: ");
        Candidate candidate = findCandidate(candidateId);

        if (candidate == null) {
            System.out.println("Candidate not found.");
            return;
        }

        if (voter.vote()) {
            candidate.addVote();
            System.out.println("Your vote was accepted!");
        }
    }

    public void searchCandidate() {
        int id = readInt("Enter candidate ID: ");
        Candidate candidate = findCandidate(id);

        if (candidate != null) {
            candidate.showInfo();
        } else {
            System.out.println("Candidate not found.");
        }
    }

    public void filterCandidates() {
        int minVotes = readInt("Enter minimum votes: ");
        boolean found = false;

        System.out.println("\\n--- FILTERED CANDIDATES ---");
        for (int i = 0; i < candidateCount; i++) {
            if (candidates[i].getVotes() >= minVotes) {
                candidates[i].showInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No candidates found.");
        }
    }

    public void deleteCandidate() {
        int id = readInt("Enter candidate ID to delete: ");
        int index = -1;

        for (int i = 0; i < candidateCount; i++) {
            if (candidates[i].getId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Candidate not found.");
            return;
        }

        for (int i = index; i < candidateCount - 1; i++) {
            candidates[i] = candidates[i + 1];
        }

        candidates[candidateCount - 1] = null;
        candidateCount--;

        System.out.println("Candidate deleted successfully!");
    }

    public void showResults() {
        if (candidateCount == 0) {
            System.out.println("No results available.");
            return;
        }

        System.out.println("\\n===== VOTING RESULTS =====");
        int maxVotes = -1;

        for (int i = 0; i < candidateCount; i++) {
            candidates[i].showInfo();

            if (candidates[i].getVotes() > maxVotes) {
                maxVotes = candidates[i].getVotes();
            }
        }

        System.out.println("\\n--- WINNER ---");
        for (int i = 0; i < candidateCount; i++) {
            if (candidates[i].getVotes() == maxVotes) {
                System.out.println(candidates[i].getName()
                        + " - " + maxVotes + " votes");
            }
        }
    }

    public void showUsers() {
        System.out.println("\\n--- ALL USERS ---");

        for (int i = 0; i < userCount; i++) {
            users[i].showInfo();
            System.out.println("----------------");
        }
    }
}
