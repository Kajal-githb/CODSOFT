import java.util.Scanner;
public class GuessNumber{
    public static void main(String args[])
    {
      double rand=Math.random(); //generate double value
      int randInt=(int)(rand*100)+1;
      //System.out.println(randInt); 
      Scanner sc=new Scanner(System.in);
      int totalAttemptsUsed=0;
      int roundsWon = 0;
      int attemptLeft=3;
      int val=3;
      System.out.println("You have  3 attempt for each round");
    while(true){
      while(attemptLeft>0){
      System.out.println("Guess what is the number ");
      int input=sc.nextInt();
       totalAttemptsUsed++;
      if(input<randInt)
      {
        System.out.println("Your input value " + input + " is smaller than the number");
      }
      else if(input>randInt)
      {
        System.out.println("Your input value " + input + " is grater than the number");
      }else{
         System.out.println("You got it right");
        roundsWon++;
         break; 
      }
      attemptLeft--; 
      if(attemptLeft==0)
      {
        System.out.println("❌ You've used all your attempts. The correct number was " + randInt);
      }
    }   
      System.out.println("Do You want to play next round ");
      System.out.println("If yes write Yes else No ");
      String str=sc.next();
      if(str.equalsIgnoreCase("No")){
        System.out.println("\n🏁 Game Over!");
                System.out.println(" Rounds won: " + roundsWon);
                System.out.println(" Total attempts used: " + totalAttemptsUsed); 
        break;
        }
        else{
          randInt=(int)(rand*100)+1;
          attemptLeft=3;
          val=3;
          System.out.println("🎮 New round started! You have 3 attempts.");
      }
      
    }
    sc.close();
  }
}