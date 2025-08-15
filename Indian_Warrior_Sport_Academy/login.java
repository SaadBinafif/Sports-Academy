package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class login extends user 
{
    public login() 
    {
        super("admin", "123");
    }

    public boolean perform_login() 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--------------------------------");
        System.out.println("********* Login *********");
        System.out.println("--------------------------------");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals(getAdminUserName()) && password.equals(getAdminPassword())) 
        {
            System.out.println("\nLogin successful!!!\n");
            return true; 
        } 
        else if (CreateAccount.login(username, password)) 
        {
            System.out.println("\nLogin successful!!!\n");
            return true;
        }
        else 
        {
            System.out.println("\nInvalid credentials. Please try again.");
            loginOrCreateAccount();
            return false; 
        }
    }

    public static void loginOrCreateAccount() 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("\nDo you have an account?");
        System.out.println("\t1. Yes");
        System.out.println("\t2. No");
        int answer = sc.nextInt();
        sc.nextLine(); 

        if (answer == 2) 
        {
             CreateAccount.createAccount();
             login obj = new login();
             boolean loggedIn = false;
             while (!loggedIn) 
             {
                 loggedIn = obj.perform_login();
             }
             return; 
            
        }
        else if(answer==1)
        {
        	login obj = new login();
        	boolean loggedIn = false;
        
        	while (!loggedIn) 
        	{
        		loggedIn = obj.perform_login();
        	}
        }
        else
        {
        	System.out.println("Please enter proper option");
        	loginOrCreateAccount();
        }
        
    }
}
