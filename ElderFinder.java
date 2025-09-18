import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ElderFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.print("Enter first person's DOB (dd-MM-yyyy): ");
        LocalDate date1 = LocalDate.parse(sc.nextLine(), formatter);

        System.out.print("Enter second person's DOB (dd-MM-yyyy): ");
        LocalDate date2 = LocalDate.parse(sc.nextLine(), formatter);

        // elder check without if-else or loop
        String result = (date1.compareTo(date2) < 0)
                ? "First person is elder."
                : (date1.compareTo(date2) > 0)
                ? "Second person is elder."
                : "Both are of same age.";

        System.out.println(result);
    }
}
