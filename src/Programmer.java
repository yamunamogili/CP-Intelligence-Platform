public class Programmer{
   private String username;
   private int rating;
   private int contests;
   private int solvedProblems;
   private String favTopic;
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
   public String getUsername(){
      return username;
   }
   public int getRating(){
      return rating;
   }
   public int getContests(){
      return contests;
   }

   public int getSolvedProblems(){
      return solvedProblems;
   }

   public String getFavTopic(){
      return favTopic;
   }

}