/* 
Sabian York
11/22/24
CS2100
The Player class represents a yahtzee player. It contains methods 
to take a turn and return the player's final score.*/
import java.util.Scanner;

public class Player
{
   private ScoreCard scoreCard;
   private boolean[] savedDice; //tracks whether each die is saved
   private String name; //player's name
   private static final int REROLLS = 2; //number of rerolls per turn
   private String input;
   Scanner keyboard = new Scanner(System.in);
   private boolean hasScored = false; //checks if the player has scored this turn
   private int rollsLeft; //number of rerolls left this turn
   DiceRoll dice; //current dice (rerolled at beginning of turn)
   CategoryValue[] categoryValueArray; //array of the integer values of each category value
   int categoryToScore;
   
   /**
   Constructor
   @param n player's name*/
   public Player(String n)
   {
      name = n;
      scoreCard = new ScoreCard();
      savedDice = new boolean[5];
      dice = new DiceRoll(); 

      categoryValueArray = new CategoryValue[13];
      for(CategoryValue cv: CategoryValue.values()) //iterates through category values and 
         categoryValueArray[cv.getValue()] = cv;    //adds the value of each to our array of category values
   }
   
   //public methods
   
   /**
   takeTurn has the player take a single turn. This includes rerolling and
   scoring a chosen category.*/
   public void takeTurn()
   {
      hasScored = false;
      for(int i = 0; i<5; i++) //unsaves all dice
      {
         savedDice[i] = false;
      }
      roll(); //rerolls all dice
      rollsLeft = REROLLS; //sets rerolls to 2
      
      while(!hasScored) //repeats until user scores
      {
         printScoreboard(); //prints player's scoreboard
         System.out.println("");
         printDice(); //prints player's current dice
         System.out.println("");
         System.out.print("Please select a die # to toggle it between save and unsave, \"roll\" or \"score\": ");
         input = keyboard.nextLine();
         System.out.println("");
         
         if (rollsLeft == 0) //forces player to score if they have no rerolls left
         {
            System.out.println("Out of rolls, you must score\n");
            score();
            hasScored = true;
         }
         
         else if (input.equals("roll") || input.equals("r")) //calls roll if user inputs "roll" or "r"
         {
            roll();
         }
         
         else if (input.equals("score") || input.equals("s")) //calls score if user inputs "score" or "s"
         {
            score();
            hasScored = true;
         }
         else //attempts to save a die using the user's input
         {
            saveDie(input);
         }
      }
   }
   
   /**
   getFinalScore returns the player's total score.
   @return player's total score*/
   public int getFinalScore()
   { 
      int s = scoreCard.score();
      if (scoreCard.scoreTop() >= 63)
      {
         s += 35;
      }
      return s;
   }
   
   /**
   getTopScore gets the top score for the player's scorecard.
   Used to check if player is eligible for the upper section bonus
   @return the total of the upper half of the player's scorecard*/
   public int getTopScore()
   {
      return scoreCard.scoreTop();
   }
   
   
   /**
   getName returns the player's name
   @return the player's name*/
   public String getName()
   {
      return name;
   }
   
   /**
   printScoreboard prints the player's current scoreboard*/
   public void printScoreboard()
   {
      System.out.printf("******* %s ******* \n", name);
      System.out.print(scoreCard);
      System.out.println("\n*********************");
   }
   
   //private methods (for use in takeTurn)
   
   /**
   roll rolls all unsaved dice*/
   private void roll()
   {
      for(int i = 0; i<5; i++)
      {
         if (!savedDice[i])
            dice.getDie(i).roll();
      }
      rollsLeft--;
   }
   
   /**
   printDice prints the value of each die and 
   whether or not they're saved.*/
   private void printDice()
   {
      System.out.println("Dice:");
      for(int i = 0; i<5;i++)
      {
         System.out.printf("%d: value %d   ", i+1, dice.getDie(i).getValue());
         if (savedDice[i])
            System.out.print("SAVE\n");
         else
            System.out.print("\n");
      }
   }
   
   /**
   score prints all unscored categories (and yahtzee if yahtzee bonus is valid),
   then prompts the user to input a category to score in, repeating until they
   enter a valid integer. then it updates the scorecard for the chosen category.*/
   private void score()
   {  
      System.out.println("Dice:");
      System.out.println(dice);
      System.out.println("Select a category that you have not scored in yet:");
      for(CategoryValue cv: CategoryValue.values())
      {
         if (!scoreCard.checkScored(cv)) //prints all unscored categories
            System.out.printf("%d: %s, %d points \n", cv.getValue() + 1, cv, scoreCard.getEvaluation(cv, dice));
         else if (cv.getValue() == 11 && scoreCard.getEvaluation(cv, dice) > 0 && //prints yahtzee if yahtzee bonus is scoreable
                  scoreCard.getCategoryScore(cv) > 0) //(if yahtzee has already been chosen, has a value above zero, and the player currently has a yahtzee)
            System.out.printf("%d: %s, %d points \n", cv.getValue() + 1, cv, 100);
      }
      hasScored = false;
      while (!hasScored) //repeats until user inputs a valid category
      {
         input = keyboard.nextLine();
         try
         {
            categoryToScore = Integer.parseInt(input)-1; //attempts to parse the input as an int
            
            if (categoryToScore >= 0 && categoryToScore <= 13 //checks if categoryToScore is a valid number and
               && !scoreCard.checkScored(categoryValueArray[categoryToScore])) //if the chosen category is unused
            {
               scoreCard.choose(categoryValueArray[categoryToScore], dice); //scores category and
               System.out.printf("You scored %d points in %s\n\n",          //prints it to console
                                 scoreCard.getCategoryScore(categoryValueArray[categoryToScore]), 
                                 categoryValueArray[categoryToScore]);
               hasScored = true;
            }
            
            else if (categoryToScore == 11                                        //checks if the chosen category is yahtzee
                     && scoreCard.getEvaluation(categoryValueArray[11], dice) > 0 //and if the current dice would get a yahtzee
                     && scoreCard.getCategoryScore(categoryValueArray[11]) > 0)   //and if yahtzee already has a non-zero value 
            {
               scoreCard.choose(categoryValueArray[categoryToScore], dice); //scores yahtzee bonus
               System.out.printf("You scored %d points in %s\n\n", 
                                 100, categoryValueArray[categoryToScore]);
               hasScored = true;
            }
            else //if invalid int is input, prints that input is an invalid category  
            {
               System.out.printf("%s is not a valid category\n",input);
            }
         }
         catch (Exception e) //if a non-int is input, prints that input is an invalid category  
         {
            System.out.printf("%s is not a valid category\n",input); 
         }
      }
   }
   
   /**
   saveDie attempts to save or unsave a die of a chosen number.
   It also prints to console if an invalid input is given.
   @param s the chosen number for the die to save or unsave.*/
   private void saveDie(String s)
   {
      try
      { 
         if (Integer.parseInt(s)>0 && Integer.parseInt(s)<6) //saves or unsaves die if valid int is input
         {
            savedDice[Integer.parseInt(s)-1] = !savedDice[Integer.parseInt(s)-1];
         }
            
         else //if invalid int is input, prints that input is an die value  
         {
            System.out.printf("%s is not a valid die value\n",s);
         }
      }  
      catch(NumberFormatException e)  //if a non-int is input, prints that input is an invalid die value 
      {
         System.out.printf("%s is not a valid die value\n",s);
      }
   }
}