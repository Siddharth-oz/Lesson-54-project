import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class index {
    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Harry", "Ron", "Hermione", "Draco", "Neville");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine();

        boolean found = names.stream()
                             .anyMatch(name -> name.equalsIgnoreCase(searchName));

        if (found)
            System.out.println(searchName + " found in the array.");
        else
            System.out.println(searchName + " not found in the array.");

        sc.close();
    }
}