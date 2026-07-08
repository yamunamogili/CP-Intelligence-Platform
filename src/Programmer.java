import java.util.*;
import java.io.*;
public class Programmer{
   String username;
   int rating;
   int contests;
   int solvedProblems;
   String favTopic;
   Programmer(String username,int rating,int contests,int solvedProblems,String favTopic){
    this.username=username;
    this.rating=rating;
    this.contests=contests;
    this.solvedProblems=solvedProblems;
    this.favTopic=favTopic;

   }
   void displayInfo(){
    System.out.println("Username: "+username);
    System.out.println("Rating: "+rating);
    System.out.println("Contests: "+contests);
    System.out.println("SolvedProblems: "+solvedProblems);
    System.out.println("FavTopic: "+favTopic);

   }

}