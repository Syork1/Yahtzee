/* 
Sabian York
11/15/24
CS2100
The Dice.java class represents a collection of dice that can
be manipulated and counted.*/

import java.util.ArrayList;

public class Dice
{
   private ArrayList<Die> dice;
   private static final int DEF_CAP = 5; //default number of dice
   
   /**
   Constructor
   initializes ArrayList to hold 5 dice*/   
   public Dice()
   {
      dice = new ArrayList<>(DEF_CAP);
   }

   /**
   Alternate constructor
   @param num number of dice to include in ArrayList*/    
   public Dice(int num)
   {
      dice = new ArrayList<>(num);
   }
   
   /**
   addDie adds a die to the ArrayList
   @param d die to add*/
   public void addDie(Die d)
   {
      dice.add(d);
   }
   
   /**
   @return number of dice in the ArrayList*/
   public int getNumDice()
   {
      return dice.size();
   }
   
   /**
   @param i index value of die to return
   @return die found at specified index value*/
   public Die getDie(int i)
   {
      return dice.get(i);
   }
   
   /**
   removeDie removes a die at a specified index value from the ArrayList and returns it
   @param i index of die to be removed
   @return the removed die*/
   public Die removeDie(int i)
   {
      Die d = dice.get(i);
      dice.remove(i);
      return d;
   }
   
   /**
   count returns the number of die that have an indicated value
   @param val value to search for
   @return number of dice with a value of val*/
   public int count(int val)
   {
      int count = 0;
      for(Die d: dice)
      {
         if (d.getValue() == val)
            count++;
      }
      return count;
   }
   
   /**
   @return total sum of all dice*/
   public int sum()
   {
      int count = 0;
      for(Die d: dice)
         count += d.getValue();
      return count;
   }
   
   /**
   contains checks if any dice have a specified value
   @param val value to search for
   @return true if one or more die of value val are found, false if not*/
   public boolean contains(int val)
   {
      for(Die d: dice)
         if(val == d.getValue())
            return true;
      return false;
   }
   
   /**
   toString returns a formatted String of the place and value of all dice.
   @return formated String of all dice and their positions*/
   @Override
   public String toString()
   {
      String s = "";
      int count = 1;
      for(Die d: dice)
      {
         s += String.format("%d: value %d \n", count, d.getValue());
         count++;
      }
      return s;
   }
}