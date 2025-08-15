package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class athleticSport extends sports 
{
	public athleticSport(String sportName, double fees, String timing, String days) 
	{
		super(sportName, fees, timing, days); 
	}
	public void displayInfo() 
	{
		System.out.println("--------------------------------------------------------------------------------------------------------------");
		System.out.println("\t\t\t\t********* " + getSportName() + " *********");
		System.out.println("--------------------------------------------------------------------------------------------------------------");

		switch(getSportName())
		{
		case "100 Meter":
			System.out.println("Information:");
        	System.out.println("	The 100 meters sprint is a short-distance race that focuses on speed and explosive power."
                    + "\n	Athletes race on a straight track, aiming to complete the distance as fast as possible.\n");
        	System.out.println("Aim:");
        	System.out.println("  Focus on enhancing speed, refining starting techniques, and improving overall fitness.");
            System.out.println("\nActivities:");
            System.out.println("	Speed endurance runs, reaction time drills, strength conditioning, Resistance sprints, "
            		+ "\n	plyometric exercises, advanced starting techniques.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		case "200 Meter":
        	System.out.println("Information:");
        	System.out.println("	The 200 meters sprint is a half-lap race that combines both speed and endurance. "
            		+ "\n	Athletes must navigate a curve and a straight stretch, requiring excellent technique, speed, and acceleration.\n");
        	System.out.println("Aim:");
        	System.out.println("  Focus on proper sprinting form, handling the curve, and acceleration techniques.");
            System.out.println("\nActivities:");
            System.out.println("	Curve running drills, sprint technique, endurance building, Speed endurance drills, curve running, "
            		+ "\n	reaction training.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		case "Javelin Throw":
			System.out.println("Information:");
        	System.out.println("	The Javelin Throw is a field event where athletes throw a spear-like object, called a javelin, as far as possible."
            		+ "\n	It requires strength, speed, and precision, as well as a strong understanding of throwing technique and form.\n");
        	System.out.println("Aim:");
        	System.out.println("  Focus on refining throwing technique, increasing distance, and improving strength and flexibility.");
            System.out.println("\nActivities:");
            System.out.println("	Basic throw drills, strength training, and coordination exercises, Plyometric exercises, advanced throw drills,"
            		+ "\n	strength and conditioning for shoulder and arm muscles.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		case "Discus Throw":
			System.out.println("Information:");
        	System.out.println("	The Discus Throw is a field event where athletes throw a heavy disc-shaped object (the discus) as far as possible."
        			+ "\n	It requires strength, balance, and technique, particularly in the rotational movement needed for an effective throw.\n");
        	System.out.println("Aim:");
        	System.out.println("  Focus on learning basic throwing techniques, proper grip, and body positioning. Emphasis on rotational movement and balance.");
            System.out.println("\nActivities:");
            System.out.println("	Basic rotational drills, strength and conditioning exercises, and introductory throw practice,"
            		+ "\n	Plyometric exercises, strength training, advanced rotational drills, and improved throwing techniques.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		case "Long Jump":
        	System.out.println("Information:");
        	System.out.println("	The Long Jump is a field event that tests speed, strength, and agility, where athletes sprint along a"
        			+ "\n	runway and jump as far as possible into a sand pit.It requires a combination of technique, sprinting ability,"
        			+ "\n	and explosive power.");
        	System.out.println("Aim:");
        	System.out.println("  Focus on building foundational sprinting skills, take-off technique, and landing accuracy, runway speed, "
        			+ "\n  and consistent landing technique.");
            System.out.println("\nActivities:");
            System.out.println("	Sprint drills, take-off techniques, and basic jumping exercises, Speed training, plyometrics, advanced jump"
            		+ "\n	technique, and form correction.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		case "Wrestling":
        	System.out.println("Information:");
        	System.out.println("	Wrestling is a combat sport focusing on grappling techniques, including throws, takedowns, pins, and submission holds."
        			+ "\n	It requires strength, agility, and endurance, with different levels of training for fitness, self-defense, and competition.");
        	System.out.println("Aim:");
        	System.out.println("  Focus on learning basic wrestling moves such as stances, takedowns,escapes,grappling techniques, counter-moves, "
        			+ "\n  endurance training, strategies for competition, with an emphasis on endurance, strength, and real-match simulation.");
            System.out.println("\nActivities:");
            System.out.println("	Drills on basic techniques,strength training, and partner practice.Intensive sparring, live wrestling, advanced, "
            		+ "\n	techniques, and strength and conditioning programs.");
            System.out.println("\n- Duration: Depends on the athlete");
            System.out.println("Fees: " + getFees()+" per Month");
    		System.out.println("Timings: " + getTiming());
    		System.out.println("Days: " + getDays());
    		System.out.println("--------------------------------------------------------------------------------------------------------------");
            break;
		}
		System.out.println("Choose Option for further Process");
        System.out.println("\t1. Enroll");
        System.out.println("\t2. Previous menu");
        System.out.println("\t3. Contact for more details");
        System.out.println("\t4. Exit");
        System.out.print("Enter your choice: ");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch (choice) 
        {
            case 1:
            	login.loginOrCreateAccount();
            	enroll enrollment = new enroll(this);
            	enrollment.collectEnrollmentDetails();
                break;
            case 2:
                sportsCategory.sportsList();
                break;
            case 3:
            	ContactUs.contact();
            	break;
            case 4:
                System.out.println("Thank you for Visiting Indian Warrior Sports Academy 😊!!!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid Option. Please select proper Option.");
                displayInfo();
	}
}
}
