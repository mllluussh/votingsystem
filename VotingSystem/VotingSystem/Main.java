import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VotingSystem system = new VotingSystem(scanner);
        int choice;

        do {
            System.out.println("\\n==============================");
            System.out.println("         VOTING SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Register voter");
            System.out.println("2. Add candidate");
            System.out.println("3. Show candidates");
            System.out.println("4. Vote");
            System.out.println("5. Search candidate");
            System.out.println("6. Filter candidates");
            System.out.println("7. Delete candidate");
            System.out.println("8. Show results");
            System.out.println("9. Show all users");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    system.registerVoter();
                    break;
                case 2:
                    system.addCandidate();
                    break;
                case 3:
                    system.showCandidates();
                    break;
                case 4:
                    system.vote();
                    break;
                case 5:
                    system.searchCandidate();
                    break;
                case 6:
                    system.filterCandidates();
                    break;
                case 7:
                    system.deleteCandidate();
                    break;
                case 8:
                    system.showResults();
                    break;
                case 9:
                    system.showUsers();
                    break;
                case 0:
                    System.out.println("Thank you for using Voting System!");
                    break;
                default:
                    System.out.println("Invalid menu option.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
