package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class CreateAccount 
{
    private static String[] usernames = new String[10];
    private static String[] passwords = new String[10];
    private static int count = 0;

    public static void createAccount()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------------------");
        System.out.println("********* Create Account *********");
        System.out.println("--------------------------------");

        System.out.print("Enter a new Username: ");
        String newUsername = sc.nextLine();
        
        System.out.print("Enter a new Password: ");
        String newPassword = sc.nextLine();

        usernames[count] = newUsername;
        passwords[count] = newPassword;
        count++;

        System.out.println("Account created successfully! You can now log in.\n");
        
    }

    public static boolean login(String username, String password) 
    {
        for (int i = 0; i < count; i++) 
        {
            if (usernames[i].equals(username) && passwords[i].equals(password)) 
            {
                return true;
            }
        }
        return false;
    }
}
