package BusResv;
import java.util.*;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class booking {
String passengerName ;
int busno;
 Date date;
booking(){
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter the passenger :");
	passengerName = scan.next();
	System.out.println("Enter the busNo :");
	busno = scan.nextInt();
	System.out.println("Enter date dd-mm-yyy");
	String date1 = scan.next();	
	SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyy");
	try {
		date=dateformat.parse(date1);
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
		
	
	public boolean isAvailable() throws SQLException {
		
		busdoa Busdoa = new busdoa();
		bookingdoa Bookingdoa = new bookingdoa();
		int cap = Busdoa.getcapacity(busno);
		
		int booked= Bookingdoa.getBooked(busno,date);
		
		return booked<cap;
	}
}

