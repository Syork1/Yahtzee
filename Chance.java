/* 
Sabian York
11/16/24
CS2100
The Chance class returns the combined value of all dice in an array.*/

public class Chance extends Category
{
   /**
   @param d dice to count
   @return the combined value of all dice.*/
   @Override
   public int evaluate(Dice d)
   {
      return d.sum();
   }
}