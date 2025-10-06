/* 
Sabian York
11/16/24
CS2100
The FullHouse class checks if an array of dice contains three 
dice with the same value, and two dice of another value.
If so, Fullhouse returns 25. If not, it returns zero.*/

public class FullHouse extends Category
{
   /**
   evaluate returns 25 if three dice have the same number
   and two other dice share another number, or zero if not.
   @param d dice to count
   @return 25 if three dice are identical and two others are also identical, zero if not.*/
   @Override
   public int evaluate(Dice d)
   {
      int tripleValue = 0;
      int doubleValue = 0;
      for(int i = 1; i <= 6; i++) //iterates through dice to find three of a kind
         if (d.count(i) >= 3)
            tripleValue = i;
       for(int i = 1; i <= 6; i++) //iterates through dice to find two of a kind that aren't
         if (d.count(i) >= 2 && i != tripleValue) //the same die value as three of a kind
            doubleValue = i;
      if (tripleValue != 0 && doubleValue != 0) //returns 25 if three of a kind and
         return 25;                             //two of a kind have both been found
      return 0;
      
   }
}
      
     