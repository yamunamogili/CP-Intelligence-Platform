import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ProgrammerManager manager = new ProgrammerManager();
        manager.loadProgrammers();
        Scanner sc = new Scanner(System.in);
        System.out.println("CP Intelligence Platform");
        System.out.println("1. Search by Username");
        System.out.println("2. Search by Rating");
        System.out.println("3. Search by Contests");
        System.out.println("4. Search by Solved Problems");
        System.out.println("5. Search by Favourite Topic");
        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();
        sc.nextLine();
        switch(ch){
            case 1:
                System.out.print("Enter Username: ");
                String username = sc.nextLine();
                manager.searchByUsername(username);
                break;
            case 2:
                System.out.print("Enter Rating: ");
                int rating = sc.nextInt();
                manager.searchByRating(rating);
                break;
            case 3:
                System.out.print("Enter Contests: ");
                int contests = sc.nextInt();
                manager.searchByContests(contests);
                break;
            case 4:
                System.out.print("Enter Solved Problems: ");
                int solvedProblems = sc.nextInt();
                manager.searchBySolvedProblems(solvedProblems);
                break;
            case 5:
                System.out.print("Enter Favourite Topic: ");
                String favTopic = sc.nextLine();
                manager.searchByFavTopic(favTopic);
                break;
            default:
                System.out.println("Invalid Choice");
        }
        sc.close();
    }
}