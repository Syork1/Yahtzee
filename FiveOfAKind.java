/* 
Sabian York
11/16/24
CS2100
The FiveOfAKind class checks if an array of dice contains five dice with the same value.
If so, FiveOfAKind returns 50. If not, it returns zero.*/

public class FiveOfAKind extends Category
{
   /**
   evaluate returns 50 if all five dice have the same number, or zero if not.
   @param d dice to count
   @return 50 if all dice are identical, zero if not.*/
   @Override
   public int evaluate(Dice d)
   {
      for(int i = 1; i <= 6; i++)
         if (d.count(i) >= 5)
            return 50;
      return 0;
   }
}