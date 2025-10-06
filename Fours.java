/* 
Sabian York
11/16/24
CS2100
The Fours class counts the combined value of all dice that rolled a four.*/

public class Fours extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled fours*/
   @Override
   public int evaluate(Dice d)
   {
      return 4 * d.count(4);
   }
}
      