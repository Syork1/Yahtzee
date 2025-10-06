/* 
Sabian York
11/16/24
CS2100
The Fives class counts the combined value of all dice that rolled a five.*/

public class Fives extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled fives*/
   @Override
   public int evaluate(Dice d)
   {
      return 5 * d.count(5);
   }
}
      