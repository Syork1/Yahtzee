/* 
Sabian York
11/16/24
CS2100
The Sixes class counts the combined value of all dice that rolled a six.*/

public class Sixes extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled sixes*/
   @Override
   public int evaluate(Dice d)
   {
      return 6 * d.count(6);
   }
}
      