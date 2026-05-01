import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class Main {
    //master account credentials
    private static final String masterUsername = "reimon";
    private static final String masterPassword = "67";

    private static Map<String, Map<String, Credential>> credentialVault = new HashMap<>();


    //master account access
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Log in ");
        System.out.print("Username: ");
        String enteredUsername = scanner.nextLine();
        System.out.print("Password: ");
        String enteredPassword = scanner.nextLine();

        //loop menu
        if (!enteredUsername.equals(masterUsername) || !enteredPassword.equals(masterPassword)) {
            System.out.println("Access Denied");
        } else {
            System.out.println("Access Granted");
            addCredential(scanner);
            while (true) {
                System.out.println("1. Add credential");
                System.out.println("2. View all credentials");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");

                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    addCredential(scanner);
                } else if (choice.equals("2")) {
                    viewCredentials(scanner);
                }
                else if (choice.equals("3")) {
                    System.out.println("Goodbye.");
                    break;
                } else {
                    System.out.println("Invalid option.");
                }
            }

        }
        scanner.close();


    }
    //add credential method
    public static void addCredential(Scanner scanner) {
        String website = "";

        while (website.isEmpty()) {
            System.out.print("Enter account website: ");
            website = scanner.nextLine();
            if (website.isEmpty()) {
                System.out.println("Field cannot be empty.");
            }
        }


        if (!credentialVault.containsKey(website)) {
            Map<String, Credential> newMap = new HashMap<>();
            credentialVault.put(website, newMap);
            System.out.println("New website added to vault.");
        }
        Map<String, Credential> siteMap = credentialVault.get(website);


        String username = "";

        while (username.isEmpty()) {
            System.out.print("Enter account username: ");
            username = scanner.nextLine();
            if (username.isEmpty()) {
                System.out.println("Field cannot be empty.");
            }
        }
            //avoids duplicate acc
        if (siteMap.containsKey(username)) {
            System.out.println("This account already exists for this website.");
            return;
        }

        String password = "";

        while (password.isEmpty()) {
            System.out.print("Enter account password: ");
            password = scanner.nextLine();
            if (password.isEmpty()) {
                System.out.println("Field cannot be empty.");
            }
        }
        Credential credential = new Credential(website, username, password);
        siteMap.put(username, credential);
        System.out.println("Account credential saved successfully.");


    }
    //look up credentials method
    public static void viewCredentials(Scanner scanner) {

        System.out.print("Enter website to view: ");
        String website = scanner.nextLine();

        if (!credentialVault.containsKey(website)) {
            System.out.println("No credentials found for this website.");
            return;
        }

        Map<String, Credential> siteMap = credentialVault.get(website);

        for (String user : siteMap.keySet()) {
            Credential c = siteMap.get(user);
            System.out.println("Username: " + user);
            System.out.println("Password: " + c.getPassword());
        }
    }



}





