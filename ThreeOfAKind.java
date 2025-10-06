/* 
Sabian York
11/16/24
CS2100
The ThreeOfAKind class checks if an array of dice contains three or more dice with 
the same number rolled, then returns the total value of all dice if so, or zero if not.*/

public class ThreeOfAKind extends Category
{
   /**
   evaluate returns the total value of all dice if three or more 
   dice have the same number, or zero if not.
   @param d dice to count
   @return total value of all dice if three or more dice are identical, zero if not.*/
   @Override
   public int evaluate(Dice d)
   {
      for(int i = 1; i <= 6; i++)
         if (d.count(i) >= 3)
            return d.sum();
      return 0;
   }
}
      