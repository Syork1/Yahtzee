/* 
Sabian York
11/16/24
CS2100
The Twos class counts the combined value of all dice that rolled a two.*/

public class Twos extends Category
{
   /**
   @param d dice to count
   @return total value of all dice that rolled twos*/
   @Override
   public int evaluate(Dice d)
   {
      return 2 * d.count(2);
   }
}
      