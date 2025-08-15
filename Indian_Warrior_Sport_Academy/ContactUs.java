package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class ContactUs
{
	public static void contact()
	{
		System.out.println("--------------------------------");
    	System.out.println("********* Contact *********");
    	System.out.println("--------------------------------");
    	
    	System.out.println("\n	Phone : 1234567890");
    	System.out.println("\n	WhatsApp :0987654321");
    	System.out.println("\n	Email : indiawarriorsportsacademy@gmail.com");
    	
    	System.out.println("\n---------Feel Free To Contact Us------\n");
    	
    	System.out.println("Choose Option for further Process\n");
    	System.out.println("	1. Return to Main menu");
    	System.out.println("	0. Exit");
    	
    	Scanner sc = new Scanner(System.in);
		int choose_from_contact = sc.nextInt();
    	if(choose_from_contact==1)
    	{
    		homePage.displayMenu();
    	}
    	else if(choose_from_contact==0)
    	{
    		System.out.println("Thank you for Visiting Indian Warrior Sports Academy 😊!!!");
			System.exit(choose_from_contact);
    	}
    	else
    	{
        	System.out.println("Please enter from the above option");
        	contact();
    	}
    	sc.close();
    	
	}
}
