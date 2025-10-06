/* 
Sabian York
11/18/24
CS2100
The ScoreCard class represents a score card with 13 categories.
Categories can be scored, and information such as their hypothetical evaluation with a set of dice
and whether or not they have been used can be gotten.*/

import java.util.ArrayList;

public class ScoreCard
{
   private ArrayList<Category> scoreCard;
   private static final int NUM_CATS = 13; //number of categories
   private int yahtzeeBonus;
   
   /**
   Constructor that adds each category to the scorecard*/
   public ScoreCard()
   {
      scoreCard = new ArrayList<>(NUM_CATS);
      scoreCard.add(new Ones());
      scoreCard.add(new Twos());
      scoreCard.add(new Threes());
      scoreCard.add(new Fours());
      scoreCard.add(new Fives());
      scoreCard.add(new Sixes());
      scoreCard.add(new ThreeOfAKind());
      scoreCard.add(new FourOfAKind());
      scoreCard.add(new FullHouse());
      scoreCard.add(new SmStraight());
      scoreCard.add(new LgStraight());
      scoreCard.add(new FiveOfAKind());
      scoreCard.add(new Chance());
      yahtzeeBonus = 0;
   }
   
   /**
   Choose updates the score for a chosen category
   @param cv category to update
   @param d dice to evaluate*/
   public void choose(CategoryValue cv, Dice d)
   {
      if (scoreCard.get(11).getScore() > 0 && getEvaluation(cv, d) == 50 
      && cv.getValue() == 11 && yahtzeeBonus < 300)
      {
         yahtzeeBonus+= 100; //adds 100 to yahtzee bonus if yahtzee has already been
      }                      //chosen, has a value greater than zero,
      else                   //and yahtzee bonus hasn't already been chosen three times.
      {
         scoreCard.get(cv.getValue()).addValue(d);
      }
   }
  
   /**
   GetEvaluation returns the score that would be achieved in a specific
   category by a set of dice
   @param cv category to evaluate
   @param d dice to evaluate
   @return evaluation of category cv with dice d*/ 
   public int getEvaluation(CategoryValue cv, Dice d)
   {
      if (scoreCard.get(11).getScore() > 0
      && cv.getValue() == 11 && yahtzeeBonus == 300)
      {
         return 0; //makes sure yahtzee bonus doesn't show up if already used three times
      } 
      return scoreCard.get(cv.getValue()).evaluate(d);
   }

   /**
   CheckScored checks whether a category has already been scored.
   @param cv category to check
   @return true if scored, false if not.*/    
   public boolean checkScored(CategoryValue cv)
   {
      return scoreCard.get(cv.getValue()).getUsed();
   }

   /**
   getCategoryScore returns the score of a category that 
   has already been scored (or 0 if not).
   @param cv category to check
   @return category's score.*/     
   public int getCategoryScore(CategoryValue cv)
   {
      return scoreCard.get(cv.getValue()).getScore();
   }

   /**
   scoreTop returns the total score of all
   die value categories (ones through sixes)
   @return combined scores of ones, twos, threes,
   fours, fives, and sixes.*/     
   public int scoreTop()
   {
      int score = 0;
      for (int i = 0; i<5; i++)
      {
         score += scoreCard.get(i).getScore();
      }
      return score;
   }

   /**
   scoreBottom returns the total score of all
   non-die value categories
   @return combined scores of three of a kind, four of a kind,
   full house, small straight, large straight, yahtzee,
   chance, and yahtzee bonus.*/      
   public int scoreBottom()
   {
      int score = yahtzeeBonus;
      for (int i = 6; i<13; i++)
      {
         score += scoreCard.get(i).getScore();
      }
      return score;
   }
   
   /**
   score returns the total score of all categories
   @return combined scores of all categories.*/  
   public int score()
   {
      return scoreTop() + scoreBottom();
   }
   
   /**
   toString returns a formatted string of all categories.
   @return formatted string containing the name 
   and current score all categories.*/
   @Override
   public String toString()
   {
   // print all categories - using CV toString
      String s = "Current Scorecard: \n";

      for (CategoryValue cv: CategoryValue.values()) 
      {
         s += String.format("%17s: %d \n", cv, scoreCard.get(cv.getValue()).getScore());
      }
      s += String.format("%17s: %d \n", "Yahtzee Bonus", yahtzeeBonus);
      s += String.format("%17s: %d \n", "Upper Total", scoreTop());
      s += String.format("%17s: %d \n", "Lower Total", scoreBottom());
      s += String.format("%17s: %d \n", "Total", score());
      return s;
   }
}