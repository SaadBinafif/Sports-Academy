package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class About 
{
	public static void about_us()
	{
		System.out.println("\n-----🏃🏋🏻🤾‍♂️🤸🏻‍♂️🏋🏽💪🏼⚽🏋🏻🏃🏽‍♀️⚽🏟🥅🥇🏓🤸🏼🏃🏋🏻🤾‍♂🏋🏻🏃🏽‍♀️⚽🏟🥅🥇---------");
        System.out.println("\n\tWelcome to Indian Warrior Sports Academy\n");
        System.out.println("-----🏃🏋🏻🤾‍♂️🤸🏻‍♂️🏋🏽💪🏼⚽🏋🏻🏃🏽‍♀️⚽🏟🥅🥇🏓🤸🏼🏃🏋🏻🤾‍♂️🏋🏻🏃🏽‍♀️⚽🏟🥅🥇---------");
        System.out.println("==================================================");
		System.out.println("\n-A premier destination for those aspiring to excel in various disciplines of sports and physical fitness."
				+ "\nOur academy is dedicated to nurturing athletes of all levels, from beginners to professionals,"
				+ "\nin a wide range of sports and combat training.\n");
		System.out.println("-At Indian Warrior Sports Academy, we believe that sports are not just a means of fitness but a way of life. "
				+ "\nWith a strong focus on discipline, determination, and holistic development, we offer specialized training"
				+ "\nprograms for individuals looking to achieve their full potential.");
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
		
		System.out.println("\n---Our Mission---\n");
		System.out.println("-Our mission is to create an environment where athletes can thrive and develop their skills with the "
				+ "\nguidance of expert coaches and state-of-the-art facilities. We aim to foster a community of warriors who are "
				+ "\nresilient, disciplined, and passionate about their chosen sport.");
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
		
		System.out.println("\n---Why Choose Us?---\n");
		System.out.println("-Expert Coaches: Our team comprises certified and experienced coaches who have trained athletes at national and international levels.\r\n"
				+ "\n-Comprehensive Programs: We offer structured training sessions tailored to the specific needs of every athlete.\r\n"
				+ "\n-State-of-the-Art Facilities: Our academy is equipped with world-class training facilities, ensuring a professional and safe environment for all.\r\n"
				+ "\n-Holistic Approach: We not only focus on physical training but also mental strength, nutrition, and recovery.");
		System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
		
		System.out.println("\n---Join Us---\n");
		System.out.println("-At Indian Warrior Sports Academy, we are committed to helping you unlock your potential, challenge your limits, and achieve your athletic goals."
				+ "\nWhether you are here to build your fitness, prepare for competition, or train as a professional athlete, we have the resources and expertise to guide "
				+ "\nyou on your journey.");
		
		System.out.println("\n****************************************************************************************************************************************************");
		
		
		System.out.println("\nSelect the Below Option\n");
		System.out.println("1 => Return To Main Menu");
		System.out.println("2 => Contact Us");
		System.out.println("100 => Exit");
		
		Scanner sc = new Scanner(System.in);
		int select = sc.nextInt();
		switch(select)
		{
		case 1 :
			homePage.displayMenu();
			break;
		case 2 : 
			ContactUs.contact();
			break;
		case 100:
			System.out.println("Thank you for Visiting Indian Warrior Sports Academy 😊!!!");
			System.exit(0);
		default : 
			System.out.println("Invalid Option. Please select proper Option.\n");
			break;
		}
	}
}
