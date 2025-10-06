/* 
Sabian York
11/16/24
CS2100
The LgStraight class checks if an array of dice contains five dice with consecutive values.
If so, LgStraight returns 40. If not, it returns zero.*/

public class LgStraight extends Category
{
   /**
   evaluate returns 40 if five dice have consecutive numbers, or zero if not.
   @param d dice to count
   @return 40 if five dice have consecutive numbers, zero if not.*/
   @Override
   public int evaluate(Dice d)
   {
      for(int i = 1; i <= 2; i++)
         if (d.count(i) >= 1 && d.count(i+1) >= 1 && d.count(i+2) >= 1 && d.count(i+3) >= 1 && d.count(i+4) >= 1)
            return 40;
      return 0;
      
   }
}
      
     