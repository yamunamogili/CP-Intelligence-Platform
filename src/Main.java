import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader("../data/programmer.txt"));
        String line;
        ArrayList<Programmer> programmers = new ArrayList<>();
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            String username = parts[0];
            int rating = Integer.parseInt(parts[1]);
            int contests = Integer.parseInt(parts[2]);
            int solvedProblems = Integer.parseInt(parts[3]);
            String favTopic = parts[4];
            Programmer p = new Programmer(username,rating,contests,solvedProblems,favTopic);
            programmers.add(p);
        }
        for (Programmer p : programmers) {
            p.displayInfo();
            System.out.println();
        }
        br.close();

        
    }
}