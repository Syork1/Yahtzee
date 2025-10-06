/* 
Sabian York
11/22/24
CS2100
The Game class plays a game of yahtzee, with each player 
taking turns until each has taken 13, then printing out
each player's final score and who won.. */

import java.util.Scanner;

public class Game
{
   Scanner keyboard = new Scanner(System.in);
   Player p1;
   Player p2;
   
   /**
   Constructor*/
   public Game()
   {
      System.out.print("Player 1 name: ");
      p1 = new Player(keyboard.nextLine());
      
      System.out.print("Player 2 name: ");
      p2 = new Player(keyboard.nextLine());
   }
   
   /**
   play simulates the game itself, with each player taking 13 turns,
   then the winner being announced.*/
   public void play()
   {
      for(int i = 0; i<13; i++)
      {
         p1.takeTurn();
         p2.takeTurn();
      }
      p1.printScoreboard();
      System.out.println("");
      p2.printScoreboard();
      
      if(p1.getTopScore() >= 63)
      {
         System.out.printf("%s received a 35 point bonus for getting an upper score of at least 63\n",p1.getName());
      }
      
      if(p2.getTopScore() >= 63)
      {
         System.out.printf("%s received a 35 point bonus for getting an upper score of at least 63\n",p2.getName());
      }
            
      System.out.printf("%s: %d points\n", p1.getName(), p1.getFinalScore());
      System.out.printf("%s: %d points\n", p2.getName(), p2.getFinalScore());
      if (p1.getFinalScore() > p2.getFinalScore())
      {
         System.out.printf("%s wins by %d points!", p1.getName(), 
                            p1.getFinalScore() - p2.getFinalScore());
      }
      
      else if (p2.getFinalScore() > p1.getFinalScore())
      {
         System.out.printf("%s wins by %d points!", p2.getName(), 
                            p2.getFinalScore() - p1.getFinalScore());
      }
      else
      {
         System.out.printf("It's a tie! Both players scored %d points.", 
                            p1.getFinalScore());
      }
   }
}