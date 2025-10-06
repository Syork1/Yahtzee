/* 
Sabian York
11/15/24
CS2100
The DiceRoll.java class extends the Dice class and allows dice to be easily rolled.*/

public class DiceRoll extends Dice
{
   private static final int NUM_DIE = 5;
   
   /**
   Constructor*/
   public DiceRoll()
   {
      super(NUM_DIE);
      
      for(int i = 0; i<NUM_DIE; i++)
      {
         addDie(new Die()); //adds five dice to the array
      }
   }
   
   /**
   Toss rolls all dice in the array.*/
   public void toss()
   {
      for(int i = 0; i<NUM_DIE; i++)
         getDie(i).roll();
   }
}