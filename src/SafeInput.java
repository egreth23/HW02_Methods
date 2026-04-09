import java.util.Scanner;

public class SafeInput {

    public static String getRegExString(Scanner pipe, String prompt, String regExPattern)
    {
        String value = "";
        boolean gotAValue = false;
        do
        {
// show the prompt
            System.out.print(prompt + ": ");
// input the data
            value = pipe.nextLine();
// test to see if it is correct
            if (value.matches(regExPattern))
            {
// We have a match this String passes!
                gotAValue = true;
            } else
            {
                System.out.println("\nInvalid input: " + value);
            }
        } while (!gotAValue);
        return value;
    }

    void main() {

    }

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";  // Set this to zero length. Loop runs until it isn’t
        do
        {
            System.out.print("\n" + prompt + ":");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;

    }

    public static int getInt(Scanner pipe, String prompt) {
        String trash;
        int reInt = 0;
        boolean gotAvalue = false;
        do
        {
            System.out.println("\n" + prompt + ":");
            if (pipe.hasNextInt()) {
                reInt = pipe.nextInt();
                pipe.nextLine();
                gotAvalue = true;
            } else
            {
                trash = pipe.nextLine();
                System.out.println("\nInvalid input: " + trash);
            }
        } while (!gotAvalue);
        return reInt;
    }


    public static double getDouble(Scanner pipe, String prompt) {
        String trash;
        double reDouble = 0;
        boolean gotAvalue = false;
        do {
            System.out.println("\n" + prompt + ":");
            if (pipe.hasNextDouble()) {
                reDouble = pipe.nextDouble();
                pipe.nextLine();
                gotAvalue = true;
            } else
            {
                trash = pipe.nextLine();
                System.out.println("\nInvalid input: " + trash);
            }

        } while (!gotAvalue);
        return reDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        String trash;
        int rangedInt = 0;
        boolean gotAvalue = false;
        do {
            System.out.println("\n" + prompt + ":");
            if (pipe.hasNextDouble()) {
                rangedInt = pipe.nextInt();
                pipe.nextLine();
                gotAvalue = true;
            } else
            {
                trash = pipe.nextLine();
                System.out.println("\nInvalid input: " + trash);
            }
        } while (!gotAvalue);
        return rangedInt;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        String trash;
        int rangedDouble = 0;
        boolean gotAvalue = false;
        do {
            System.out.println("\n" + prompt + ":");
            if (pipe.hasNextDouble()) {
                rangedDouble = pipe.nextInt();
                pipe.nextLine();
                gotAvalue = true;
            } else
            {
                trash = pipe.nextLine();
                System.out.println("\nInvalid input: " + trash);
            }
        } while (!gotAvalue);
        return rangedDouble;
    }
    //public static boolean getYNConfirm(Scanner pipe, String prompt)
   // {
      //{
            //String value = "";
           // boolean gotAValue = false;
           // do
           // {
// show the prompt
                //System.out.print(prompt + ": ");
// input the data
               // value = pipe.nextLine();
// test to see if it is correct
               // if (value.equals(prompt))
                {
// We have a match this String passes!
                  //  gotAValue = true;
               // } else
                {
             //       System.out.println("\nInvalid input: " + value);
                }
          //  } while (!gotAValue);
        //    return value;
        }

    //}
}

















