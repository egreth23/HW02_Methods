import java.util.Scanner;

    public class RegExInputMethod {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            String SSN = "";
            String mNumber = "";
            String zipCode = "";


            SSN = SafeInput.getRegExString(in, "Enter your SSN: ", "\\d{3}-\\d{2}-\\d{4}");
            mNumber = SafeInput.getRegExString(in, "Enter your M number: ", "(M|m)\\d{8}");
            zipCode = SafeInput.getRegExString(in, "Enter your ZipCode", "\\d{5}-\\d{4}");

        }
    }