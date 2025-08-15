package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class enroll
{
    private String userName;
    private String userEmail;
    private int userAge;
    private sports sport; 
    
    public enroll(sports sport) 
    {
        this.sport = sport;
    }

    public void collectEnrollmentDetails() 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("-----------------------------------------------------------");
        System.out.println("********* Enroll in " + sport.getSportName() + " *********");
        System.out.println("-----------------------------------------------------------");
        System.out.println("\nPlease Enter your details\n");
        System.out.print("Enter your name: ");
        this.userName = sc.nextLine();

        System.out.print("Enter your Email: ");
        this.userEmail = sc.nextLine();

        System.out.print("Enter your age: ");
        this.userAge = Integer.parseInt(sc.nextLine());

        confirmEnrollment();
    }

    private void confirmEnrollment() 
    {
        System.out.println("\nEnrollment Confirmed! Here are the details:\n");
        System.out.println("Name: " + userName);
        System.out.println("Email: " + userEmail);
        System.out.println("Age: " + userAge);
        System.out.println("Sport: " + sport.getSportName());
        System.out.println("Fees: " + sport.getFees());
        System.out.println("Timing: " + sport.getTiming());
        System.out.println("Days: " + sport.getDays());
        System.out.println("\nThank you for enrolling in "+sport.getSportName());
        
        BillReceipt.confirmPayment(userName, userEmail, userAge, sport.getSportName(), sport.getFees(), sport.getTiming(), sport.getDays());
    }
    
}
