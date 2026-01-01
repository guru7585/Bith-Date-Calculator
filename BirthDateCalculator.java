package dateandtimeapi;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BirthDateCalculator {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Below Enter Your Completed Years Months and Days from Your Birth Date Like 11 Years 10 Months 24 Days");
		System.out.print("Enter Your Completed Years From Your Birth Date : - ");
		int years = sc.nextInt();
		
		System.out.print("Enter Your Completed Months : - ");
		int months = sc.nextInt();
		
		System.out.print("Enter Your Completed Days : - ");
		int days = sc.nextInt();
		
		LocalDate currentDate = LocalDate.now();
		
		LocalDate birthDate = currentDate.minusYears(years).minusMonths(months).minusDays(days);
		
		DayOfWeek birthDay = birthDate.getDayOfWeek();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
		String formattedBirthDate = birthDate.format(formatter);
		
		System.out.println("Your Birth Date is : - "+formattedBirthDate);
		System.out.println("Your Birth Day is : - "+birthDay);
		
	}

}
