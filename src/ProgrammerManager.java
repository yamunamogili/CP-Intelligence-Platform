import java.io.*;
import java.util.*;

public class ProgrammerManager {

    ArrayList<Programmer> programmers = new ArrayList<>();

    void loadProgrammers() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("../data/programmer.txt"));
        String line;
        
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
        br.close();
    }
    void displayAllProgrammers(){
        for (Programmer p:programmers) {
            p.displayInfo();
            System.out.println();
        }
    }
    void searchByUsername(String searchName){
        boolean found=false;
        for(Programmer p:programmers){
            if(p.getUsername().equalsIgnoreCase(searchName)){
                p.displayInfo();
                found=true;
            }
        }
        if(!found){
        System.out.println("Programmer not found!");
        }
    }
    void searchByRating(int searchRating){
        boolean found=false;
        for(Programmer p:programmers){
            if(p.getRating()==searchRating){
                p.displayInfo();
                found=true;
            }
        }
        if(!found){
        System.out.println("programmer not found!"); 
        }
    }
    void searchByContests(int searchContests){
        boolean found=false;
        for(Programmer p:programmers){
            if(p.getContests()==searchContests){
                p.displayInfo();
                found=true;
            }
        }
        if(!found){
        System.out.println("programmer not found!"); 
        }
    }
    void searchBySolvedProblems(int searchsolvedProblems){
        boolean found=false;
        for(Programmer p:programmers){
            if(p.getSolvedProblems()==searchsolvedProblems){
                p.displayInfo();
                found=true;
            }
        }
        if(!found){
        System.out.println("programmer not found!"); 
        }
    }
    void searchByFavTopic(String searchfavTopic){
        boolean found=false;
        for(Programmer p:programmers){
            if(p.getFavTopic().equalsIgnoreCase(searchfavTopic)){
                p.displayInfo();
                found=true;
            }
        }
        if(!found){
        System.out.println("Programmer not found!");
        }
    }
}