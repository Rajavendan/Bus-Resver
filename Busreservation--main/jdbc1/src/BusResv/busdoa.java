package BusResv;

import java.sql.*;

public class busdoa {
public static void displaybusinfo() throws SQLException {
	String query = "select * from buses";
	Connection con = DbConnection.getConnection();
	Statement st = con.createStatement();
	ResultSet rs=st.executeQuery(query);
	
	while(rs.next()) {
		System.out.println(" Busno : "+rs.getInt(1));
		if( rs.getInt(2)==0)
			System.out.println(" Ac : no ");
		else
			System.out.println(" Ac : Yes ");
		System.out.println( " Capacity : "+rs.getInt(3));
	}
	System.out.println("-----------------------");
	
	}
public static int getcapacity(int busno) throws SQLException{
	String query = "select capacity from buses where busno ="+busno;
	Connection con = DbConnection.getConnection();
	Statement st = con.createStatement();
	ResultSet rs = st.executeQuery(query);
	rs.next();
	return rs.getInt(1 );
	}
}
