import java.util.Scanner;
public class BirthDateTime

{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int year = 0;
        int month = 0;
        int day = 0;
        int hour = 0;
        int minute = 0;
        year = SafeInput.getInt(in, "Enter your favorite Integer");
        month = SafeInput.getInt(in, "Enter your favorite Double");
        day =  SafeInput.getInt(in, "Enter your favorite Double");
        hour = SafeInput.getInt(in, "Enter your favorite Double");
        minute = SafeInput.getInt(in, "Enter your favorite Double");

    }
}
