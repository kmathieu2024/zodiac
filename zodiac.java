/*Kimberly Mathieu
Zodiacs Information: https://www.britannica.com/topic/zodiac
Zodiac Elements: https://en.wikipedia.org/wiki/Astrology_and_the_classical_elements#:~:text=Spring%20(wet%20becoming%20hot)%20%E2%80%93,Water%20%E2%80%93%20Cancer%2C%20Scorpio%2C%20Pisces*/

import java.util.Scanner;

public class zodiac
{
   public static void main(String[] args)
   {
      //set up keyboard
      Scanner keyboard = new Scanner(System.in);
      
      //get birth month
      System.out.print("Enter your first name: ");
      String firstName = keyboard.nextLine();
      System.out.print("Enter your birthday month (1-12): ");
      int monthBD = keyboard.nextInt();
      
      //validate month
      while(monthBD < 1 || monthBD > 12)
      {
         System.out.print("Invalid entry. Enter a number between 1 and 12: ");
         monthBD = keyboard.nextInt();
      }
      
      //get birth date
      int dayBD;
      switch(monthBD)
      {
         case 4:
         case 6:
         case 9:
         case 11:
            System.out.print("Enter the day you were born (1-30): ");
            dayBD = keyboard.nextInt();
            
            //validate input
            while(dayBD < 1 || dayBD > 30)
            {
               System.out.print("Invalid entry. Enter a day between 1 and 30: ");
               dayBD = keyboard.nextInt();
            }
            break;
         case 2:
            System.out.print("Enter the day you were born (1-29): ");
            dayBD = keyboard.nextInt();
            
            //validate input
            while(dayBD < 1 || dayBD > 29)
            {
               System.out.print("Invalid entry. Enter a day between 1 and 29: ");
               dayBD = keyboard.nextInt();
            }
            break;
         default:
            System.out.print("Enter the day you were born (1-31): ");
            dayBD = keyboard.nextInt();
            
            //validate input
            while(dayBD < 1 || dayBD > 31)
            {
               System.out.print("Invalid entry. Enter a day between 1 and 31: ");
               dayBD = keyboard.nextInt();
               

            }  
      }
      
      //switch month from number to word
      String monthString = " ";
      switch(monthBD)
      {
         case 1:
            monthString = "January";
            break;
         case 2:
            monthString = "February";
            break;
         case 3:
            monthString = "March";
            break;
         case 4:
            monthString = "April";
            break;
         case 5:
            monthString = "May";
            break;
         case 6:
            monthString = "June";
            break;
         case 7:
            monthString = "July";
            break;
         case 8:
            monthString = "August";
            break;
         case 9:
            monthString = "September";
            break;
         case 10:
            monthString = "October";
            break;
         case 11:
            monthString = "November";
            break;
         default:
            monthString = "December";
      }
      
      //get zodiac sign
      String zodiacSign = " ";
      if((monthBD == 3 && dayBD > 20) || (monthBD == 4 && dayBD <= 19))
         zodiacSign = "Aries";
      else if((monthBD == 4 && dayBD > 19) || (monthBD == 5 && dayBD <= 20))
         zodiacSign = "Taurus";
      else if((monthBD == 5 && dayBD > 20) || (monthBD == 6 && dayBD <= 21))
         zodiacSign = "Gemini";
      else if((monthBD == 6 && dayBD > 21) || (monthBD == 7 && dayBD <= 22))
         zodiacSign = "Cancer";
      else if((monthBD == 7 && dayBD > 22) || (monthBD == 8 && dayBD <= 22))
         zodiacSign = "Leo";
      else if((monthBD == 8 && dayBD > 22) || (monthBD == 9 && dayBD <= 22))
         zodiacSign = "Virgo";
      else if((monthBD == 9 && dayBD > 22) || (monthBD == 10 && dayBD <= 23))
         zodiacSign = "Libra";
      else if((monthBD == 10 && dayBD > 23) || (monthBD == 11 && dayBD <= 21))
         zodiacSign = "Scorpio";
      else if((monthBD == 11 && dayBD > 21) || (monthBD == 12 && dayBD <= 21))
         zodiacSign = "Sagittarius";
      else if((monthBD == 12 && dayBD > 21) || (monthBD == 1 && dayBD <= 19))
         zodiacSign = "Capricorn";
      else if((monthBD == 1 && dayBD > 19) || (monthBD == 2 && dayBD <= 18))
         zodiacSign = "Aquarius";
      else
         zodiacSign = "Pisces";
      
      System.out.println("Hi " + firstName + ", you were born on " + dayBD +
      " of " + monthString + ", and your zodiac sign is " + zodiacSign + ".");
      
      //get zodiac symbol
      String zodiacSymbol = " ";
      if(zodiacSign.equals("Aries"))
         zodiacSymbol = "Ram";
      else if(zodiacSign.equals("Taurus"))
         zodiacSymbol = "Bull";
      else if(zodiacSign.equals("Gemini"))
         zodiacSymbol = "Twins";
      else if(zodiacSign.equals("Cancer"))
         zodiacSymbol = "Crab";
      else if(zodiacSign.equals("Leo"))
         zodiacSymbol = "Lion";
      else if(zodiacSign.equals("Virgo"))
         zodiacSymbol = "Virgin";
      else if(zodiacSign.equals("Libra"))
         zodiacSymbol = "Balance";
      else if(zodiacSign.equals("Scorpio"))
         zodiacSymbol = "Scorpion";
      else if(zodiacSign.equals("Sagittarius"))
         zodiacSymbol = "Archer";
      else if(zodiacSign.equals("Capricorn"))
         zodiacSymbol = "Goat";
      else if(zodiacSign.equals("Aquarius"))
         zodiacSymbol = "Water Bearer";
      else
         zodiacSymbol = "Fish";
      
      System.out.println("Based on your sign " + zodiacSign +
      ", your zodiac symbol is " + zodiacSymbol + ".");
      
      //get zodiac element
      String zodiacElement = " ";
      switch(zodiacSign)
      {
         case "Aries":
         case "Leo":
         case "Sagittarius":
            zodiacElement = "fire";
            break;
         case "Taurus":
         case "Virgo":
         case "Capricorn":
            zodiacElement = "earth";
            break;
         case "Gemini":
         case "Libra":
         case "Aquarius":
            zodiacElement = "air";
            break;
         default:
            zodiacElement = "water";
      }
      
      //zodiac element guessing elements
      keyboard.nextLine();
      for(int a = 0; a < 3; a++)
      {
         System.out.print("Guess your zodiac element (fire, earth, air, or water): ");
         String guess = keyboard.nextLine();
         guess = guess.toLowerCase();
         
         if(guess.equals(zodiacElement))
            break;
         
         System.out.println("Incorrect guess.");

      }
      
      System.out.println("Based on your sign " + zodiacSign +
      ", your element is " + zodiacElement + ".");     
     
   }
   
}