public class EnumDriver
{
   public static void main(String [] args)
   {         
         // one category value
         CategoryValue cv1 = CategoryValue.ONES;
         System.out.println(cv1.getValue());
         System.out.println(cv1); // invokes toString
         
         // print all categories - using CV toString
         for (CategoryValue cv: CategoryValue.values()) 
         {
            System.out.printf("%15s\n", cv);
         }

   }
}