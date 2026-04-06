import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class Main {

    private static final String masterUsername = "reimon";
    private static final String masterPassword = "67";

    Map<String, Map<String, Credential >> credentialVault = new HashMap<>();




    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Log in ");
            System.out.print("Username: ");
            String enteredUsername = scanner.nextLine();
            System.out.print("Password: ");
            String enteredPassword = scanner.nextLine();


            if (!enteredUsername.equals(masterUsername) || !enteredPassword.equals(masterPassword)) {
                System.out.println("Access Denied");
            }
            else{
                    System.out.println("Access Granted");
                }
            scanner.close();




        }
    public void addCredential(){
        


    }



}
