public class KillCilantro {
   public static String killCilantro(String stringCilantro) {
      int i = 0;
      String newFixedString = "";
      for (i = 0; i < stringCilantro.length(); i++) {
      // parse string until finding "cilantro". use "c" as a sort of trigger? then move on to checking the next 7 letters for "ilantro"?
         if (i <= stringCilantro.length() - 8) {
            if (stringCilantro.substring(i, i + 8).equals("cilantro")) {
              System.out.println("found cilantro at " + i + ", " + (i + 8));
              newFixedString += "parsley";
              i += 7;
                   }
          }
         else {
            newFixedString += stringCilantro.substring(i, i + 1);
            }
       }
       return newFixedString;
   }
   
   public static void main(String[] args) {
      System.out.println(killCilantro("cilantro rice"));
      }
 }
   
   // find substring up to "cilantro", 
             