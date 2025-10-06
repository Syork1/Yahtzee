/* 
Sabian York
11/15/24
CS2100
The Category class is an abstract class containing getters and 
the abstract method evaluate.*/


public abstract class Category
{
   private int score;
   private boolean used = false;
   
   /**
   @return int the number of points the chosen category evaluates to*/
   public abstract int evaluate(Dice d);
   
   /**
   addValue calls the evaluate method and adds the result to the player's score
   @param d dice to evaluate*/
   public void addValue(Dice d)
   {
      score += evaluate(d);
      used = true;
   }
   
   /**
   @return player's total score*/
   public int getScore()
   {
      return score;
   }
   
   /**
   @return true if category is used, false if not*/
   public boolean getUsed()
   {
      return used;
   }
}