package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class combatSport extends sports 
{
	Scanner sc = new Scanner(System.in);
	public combatSport(String sportName, double fees, String timing, String days)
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
			case "Mixed Martial Arts(MMA)":
				System.out.println("\nWhat you want to learn. Select below Option.");
		        System.out.println("1. Self-Defense Program");
		    	System.out.println("2. Competition Program");
		    	System.out.println("3. Previous menu");
		    	String sportsProgram1 = "Self-Defense Program";
		    	String sportsProgram2 = "Competition Program";
		    	int choose = sc.nextInt();
		    	switch(choose)
		    	{
		    		case 1: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sportsProgram1+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		            	System.out.println("	Mixed Martial Arts (MMA) is a full-contact combat sport that combines techniques from various martial arts disciplines,"
		            			+ "\n	 including boxing, wrestling, jiu-jitsu, and Muay Thai. It’s known for both self-defense applications and competition-based training.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on practical self-defense techniques, including striking, grappling, and ground defense."
		            			+ "\n  Emphasis on defending against real-world attacks.");
		                System.out.println("\nActivities:");
		                System.out.println("	Self-defense drills, situational awareness training, and basic striking techniques.");
		                System.out.println("\n- Duration: Depends on the Learner");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		                
		    		case 2: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sportsProgram2+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		                System.out.println("	Mixed Martial Arts (MMA) is a full-contact combat sport that combines techniques from various martial arts disciplines,"
		            			+ "\n	including boxing, wrestling, jiu-jitsu, and Muay Thai. It’s known for both self-defense applications and competition-based training.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on advanced techniques for MMA competitions, including striking, grappling, submission techniques, and fight strategy."
		            			+ "\n  Heavy emphasis on conditioning and sparring.");
		                System.out.println("\nActivities:");
		                System.out.println("	Sparring, advanced grappling and striking drills, strength and conditioning, fight strategy, and endurance training.");
		                System.out.println("\n- Duration: Depends on the Fighter");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		    		
		    		case 3:
		    			sportsCategory.sportsList();
		    			break;
		    		
		    		default:
		                System.out.println("Invalid Option. Please select proper1 Option.");
		                displayInfo();
		    }
		    break;
			case "Boxing":
				System.out.println("\nWhat you want to learn. Select below Option.");
		        System.out.println("1. Boxing – Amateur Competition");
		    	System.out.println("2. Boxing – Pro Competition");
		    	System.out.println("3. Previous menu");
		    	String sports_Program = "Amateur Competition";
		    	String sports_Program2 = "Pro Competition";
		    	int choose1 = sc.nextInt();
		    	switch(choose1)
		    	{
		    		case 1: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sports_Program+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		            	System.out.println("	Boxing is a combat sport that emphasizes striking with the fists while using defensive techniques to avoid being hit."
		            			+ "\n	 It requires a combination of strength, agility, and tactical thinking, with levels ranging from self-defense training to competitive fighting.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on refining techniques, increasing punching power and accuracy, and developing stamina for amateur-level competition.");
		                System.out.println("\nActivities:");
		                System.out.println("	Sparring, mitt work, advanced footwork drills, and conditioning.");
		                System.out.println("\n- Duration: Depends on the Learner");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		                
		    		case 2: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sports_Program2+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		                System.out.println("	Boxing is a combat sport that emphasizes striking with the fists while using defensive techniques to avoid being hit."
		            			+ "\n	 It requires a combination of strength, agility, and tactical thinking, with levels ranging from self-defense training to competitive fighting.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on preparing for professional competition by enhancing endurance, strategy, power, and speed, with an emphasis on advanced"
		            			+ "\n  sparring and fight tactics.");
		                System.out.println("\nActivities:");
		                System.out.println("	High-intensity sparring, heavy bag work, fight conditioning, and strategy sessions.");
		                System.out.println("\n- Duration: Depends on the Fighter");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		    		
		    		case 3:
		    			sportsCategory.sportsList();
		    			break;
		    		
		    		default:
		                System.out.println("Invalid Option. Please select proper1 Option.");
		                displayInfo();
		    	}
		    	break;
			case "Gym (Bodybuilding and Fitness)":
				System.out.println("\nWhich program you want to Join?. Select below Option.");
		    	System.out.println("	1. Weight Loss Program");
		        System.out.println("	2. General Fitness Program");
		        System.out.println("	3. Bodybuilding Competition Program");
		    	System.out.println("	4. Previous menu");
		    	String sportsProgram_1 = "Weight Loss Program";
		    	String sportsProgram_2 = "General Fitness Program";
		    	String sportsProgram_3 = "Bodybuilding Competition Program";
		    	int choose2 = sc.nextInt();
		    	switch(choose2)
		    	{
		    		case 1: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sportsProgram_1+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		            	System.out.println("	The Gym program is designed for individuals aiming for different fitness goals, including weight loss, general fitness, "
		            			+ "\n	 and bodybuilding competitions. Each program offers tailored exercises and training regimens to help members achieve their personal goals.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on high-intensity cardio workouts, strength training, and flexibility exercises to promote fat loss and muscle toning.");
		                System.out.println("\nActivities:");
		                System.out.println("	Circuit training, HIIT (High-Intensity Interval Training), cardio exercises (treadmill, cycling), and resistance training.");
		                System.out.println("\n- Duration: Depends on the Learner");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		                
		    		case 2: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sportsProgram_2+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		            	System.out.println("	The Gym program is designed for individuals aiming for different fitness goals, including weight loss, general fitness, "
		            			+ "\n	 and bodybuilding competitions. Each program offers tailored exercises and training regimens to help members achieve their personal goals.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on overall physical fitness, strength building, flexibility, and endurance. Ideal for maintaining a healthy lifestyle.");
		                System.out.println("\nActivities:");
		                System.out.println("	Strength training, flexibility exercises, moderate cardio, core workouts, and functional movements.");
		                System.out.println("\n- Duration: Depends on the Fighter");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		    		case 3: 
		    			System.out.println("---------------------------------------------------------------------------");
		                System.out.println("********* " + getSportName() +" ===> "+ sportsProgram_3+" *********");
		                System.out.println("---------------------------------------------------------------------------");
		                System.out.println("Information:");
		            	System.out.println("	The Gym program is designed for individuals aiming for different fitness goals, including weight loss, general fitness, "
		            			+ "\n	 and bodybuilding competitions. Each program offers tailored exercises and training regimens to help members achieve their personal goals.");
		            	System.out.println("Aim:");
		            	System.out.println("  Focus on advanced weight training, muscle building, and competition preparation, including strength, size, and definition development. "
		            			+ "\n	Diet and posing practices included.");
		                System.out.println("\nActivities:");
		                System.out.println("	Heavy weightlifting, advanced resistance training, hypertrophy workouts, diet and nutrition guidance, posing practice.");
		                System.out.println("\n- Duration: Depends on the Fighter");
		                System.out.println("Fees: " + getFees()+" per Month");
		        		System.out.println("Timings: " + getTiming());
		        		System.out.println("Days: " + getDays());
		                System.out.println("----------------------------------------------------------------");
		                break;
		    		case 4:
		    			sportsCategory.sportsList();
		    			break;
		    		
		    		default:
		                System.out.println("Invalid Option. Please select proper1 Option.");
		                displayInfo();
		    	}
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
            	displayInfo();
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
	}
	}
}
