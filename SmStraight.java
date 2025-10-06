/* 
Sabian York
11/16/24
CS2100
The SmStraight class checks if an array of dice contains four or more dice with consecutive values.
If so, SmStraight returns 30. If not, it returns zero.*/

public class SmStraight extends Category
{
   /**
   evaluate returns 30 if four or more dice have consecutive numbers, or zero if not.
   @param d dice to count
   @return 30 if four or more dice have consecutive numbers, zero if not.*/
   @Override
   public int evaluate(Dice d)
   {
      for(int i = 1; i <= 3; i++)
         if (d.count(i) >= 1 && d.count(i+1) >= 1 && d.count(i+2) >= 1 && d.count(i+3) >= 1)
            return 30;
      return 0;
   }
}
      
     