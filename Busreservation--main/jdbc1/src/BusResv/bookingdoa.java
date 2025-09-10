package BusResv;
import java.util.Date;
import java.sql.*;
public class bookingdoa {

	public  int getBooked(int busno , Date date)throws SQLException {
		
		
		Connection con = DbConnection.getConnection()	;
		String query = " select count(name) from booking where busno= ? and travel_date = ? ";
		PreparedStatement pst = con.prepareStatement(query);
		java.sql.Date sqldate = new java.sql.Date(date.getTime());
		pst.setInt(1, busno);
		pst.setDate(2, sqldate);
		
		ResultSet rs = pst.executeQuery();
		rs.next();
		return rs.getInt(1);
		
	}
	public void addBooking(booking book)throws SQLException {
		String query  = " insert into booking values (?,?,?)";
		Connection con = DbConnection.getConnection();
		PreparedStatement pst = con.prepareStatement(query);
		java.sql.Date sqldate = new java.sql.Date(book.date.getTime());
		pst.setString(1, book.passengerName);
		pst.setInt(2,book.busno );
		pst.setDate(3, sqldate);
		pst.executeUpdate();
		 
	}
	
}
