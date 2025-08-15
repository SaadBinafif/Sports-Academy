package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class BillReceipt 
{
    static Scanner sc = new Scanner(System.in);

    public static void confirmPayment(String name, String email, int age, String sportName, double fees, String time, String days) 
    {
        System.out.println("\nPlease confirm your payment:");
        System.out.println("\t1. Confirm Payment");
        System.out.println("\t2. Cancel Enrollment");
        System.out.print("Enter your choice: ");
        
        int choice = sc.nextInt();
        if (choice == 1) 
        {
            paymentProcess(name, email, age, sportName, fees, time, days);
        }
        else if (choice == 2) 
        {
            System.out.println("Enrollment canceled. We hope to see you again!");
        }
        else
        {
            System.out.println("Invalid choice. Please try again.");
            confirmPayment(name, email, age, sportName, fees, time, days);
        }
    }

    private static void paymentProcess(String name, String email, int age, String sportName, double fees, String time, String days) 
    {
        System.out.println("\nChoose a payment method:");
        System.out.println("\t1. Credit Card");
        System.out.println("\t2. Cash");
        System.out.println("\t3. Previous menu");
        System.out.println("\t100. Exit");
        System.out.print("Enter your choice: ");
        
        int paymentMethod = sc.nextInt();
        sc.nextLine();

        switch (paymentMethod)
        {
            case 1:
                processCardPayment("Credit Card", name, email, age, sportName, fees, time, days);
                break;
            case 2:
            	System.out.println("\n--------------------------------------");
                System.out.println("\t********* Cash *********");
                System.out.println("--------------------------------------\n");
                System.out.println("Please visit our academy for cash payment. Until payment is confirmed, your enrollment is on hold.\n\n");
                break;
            case 3:
                confirmPayment(name, email, age, sportName, fees, time, days);
                break;
            case 100:
                System.out.println("Thank you for visiting Indian Warrior Sports Academy 😊!!!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                paymentProcess(name, email, age, sportName, fees, time, days); 
        }
    }

    private static void processCardPayment(String card, String name, String email, int age, String sportName, double fees, String time, String days) 
    {
        System.out.println("\nYou have selected " + card);
        System.out.print("Enter your card number (16 digits): ");
        
        String cardNumber = sc.nextLine();
        if (cardNumber.length() == 16) 
        {
            System.out.print("Enter CVV (3 digits): ");
            String cvv = sc.nextLine();

            if (cvv.length() == 3) 
            {
                System.out.println("\nPayment successful through " + card + "!");
                paymentSuccess(name, email, age, sportName, fees, time, days);
            }
            else 
            {
                System.out.println("Invalid CVV. Please try again.");
                processCardPayment(card, name, email, age, sportName, fees, time, days);
            }
        }
        else 
        {
            System.out.println("Invalid card number. Please try again.");
            processCardPayment(card, name, email, age, sportName, fees, time, days);
        }
    }

    private static void paymentSuccess(String name, String email, int age, String sportName, double fees, String time, String days) 
    {
        System.out.println("\n-------- Payment confirmed! Thank you for your payment. --------\n");
        generateBill(name, email, age, sportName, fees, time, days);
    }

    private static void generateBill(String name, String email, int age, String sportName, double fees, String time, String days) 
    {
        System.out.println("\n=======================================================");
        System.out.println("\t              BILL RECEIPT           ");
        System.out.println("=======================================================");
        System.out.println("\t\tName          : " + name);
        System.out.println("\t\tEmail         : " + email);
        System.out.println("\t\tAge           : " + age + " years");
        System.out.println("\t\tEvent         : " + sportName);
        System.out.println("\t\tTotal Fees    : ₹" + fees + " per month");
        System.out.println("\t\tTiming        : " + time);
        System.out.println("\t\tSchedule      : " + days);
        System.out.println("--------------------------------------------------------");
        System.out.println("\nThank you for enrolling in the " + sportName + " event!");
        System.out.println("\t\n------ You can join from tomorrow 😊!!! ----\n\n");
    }
}
