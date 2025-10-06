/* 
Sabian York
11/16/24
CS2100
The Ones class counts the combined value of all dice that rolled a one.*/

public class Ones extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled ones*/
   @Override
   public int evaluate(Dice d)
   {
      return 1 * d.count(1);
   }
}
      