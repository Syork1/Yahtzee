/* 
Sabian York
11/15/24
CS2100
The Die class represents a single die.
The die can be rolled to get a random int between 1 and 6,
and can return the result as an int or string.*/

import java.util.Random;

public class Die
{
   private int value;
   private static final int SIDES = 6;
   private static Random r = new Random();
   
   /**
   Constructor*/
   public Die()
   {
      roll();
   }
   
   /**
   Sets die's value to a random int from 1 to 6*/
   public void roll()
   {
      value = 1 + r.nextInt(SIDES);
   }
   
   /**
   @return the die's value (int)*/   
   public int getValue()
   {
      return value;
   }

   
   /**
   @return the die's value (String)*/   
   @Override  
   public String toString()
   {
      return String.format("" + value);
   }
}