import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first three digits of your bank account number: ");
        String userPrefix = scanner.nextLine().trim();

        if (!userPrefix.matches("\\d{3}")) {
            System.out.println("Invalid input. Please enter exactly 3 digits (e.g., 102, 114, 116).");
            return;
        }

        String fileUrl = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";
        boolean found = false;

        try {
            URL url = URI.create(fileUrl).toURL();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), Charset.forName("Cp1250")))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }

                    String[] columns = line.split("\t");

                    if (columns.length >= 2) {
                        String abbreviatedBankNumber = columns[0].trim();
                        String bankName = columns[1].trim();

                        if (abbreviatedBankNumber.startsWith(userPrefix)) {
                            System.out.println("Bank found!");
                            System.out.println("Abbreviated bank number: " + abbreviatedBankNumber);
                            System.out.println("Bank name: " + bankName);
                            System.out.println("You have an account in: " + bankName);
                            found = true;
                            break;
                        }
                    }
                }
            }

            if (!found) {
                System.out.println("No bank found matching the prefix: " + userPrefix);
            }

        } catch (IOException e) {
            System.out.println("Error loading data from NBP website: " + e.getMessage());
        }
    }
}