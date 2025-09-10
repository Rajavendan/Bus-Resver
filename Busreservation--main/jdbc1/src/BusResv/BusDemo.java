package BusResv;
import java.util.*;
import java.sql.*;
public class BusDemo {

	public static void main(String[] args)  {
		try {
		busdoa Busdoa = new busdoa(); 
		Busdoa.displaybusinfo();
		
		int UserOpt = 1;
		Scanner scanner = new Scanner(System.in);
		
		
		
		while(UserOpt ==1) {
			System.out.println("Enter 1 to Book and 2 to exit ");
			UserOpt = scanner.nextInt();
			if(UserOpt ==1)
			{
				booking books = new booking();
				if(books.isAvailable()) {
					bookingdoa Bookingdoa = new bookingdoa();
					Bookingdoa.addBooking(books);
					System.out.println(" Your booking is confirmed ");
				}
				else {
					System.out.println("Sry the bus is full please try another date or bus");
				}
				
			}
			
			
		}}
		
		catch(Exception e) {
			System.out.println(e);
		}

	}

}
