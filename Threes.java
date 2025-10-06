/* 
Sabian York
11/16/24
CS2100
The Threes class counts the combined value of all dice that rolled a three.*/

public class Threes extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled threes*/
   @Override
   public int evaluate(Dice d)
   {
      return 3 * d.count(3);
   }
}
      