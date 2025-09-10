package jdbc1;
import java.sql.*;
public class jdbcdemo {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		batchdemo();

	}
	public static void readRecords() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        String query = "SELECT * FROM employee";

        Connection con = DriverManager.getConnection(url, userName, password);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        
        while(rs.next()) {
        System.out.println("Id is "+rs.getInt(1));
        System.out.println("Name is "+rs.getString(2));
        System.out.println("Salary is "+rs.getInt(3));}
        
        con.close();
	}
	public static void insertRecord () throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        String query = "insert into employee values(4,'priya',25000)";

        Connection con = DriverManager.getConnection(url, userName, password);
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        
       
        System.out.println("no of rows affected "+rows);
        con.close();
	}
	public static void insertvar()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id =  5;
        String name = "Varun";
        int salary = 30000;
        
        String query = "insert into employee values(" + id +",'"+name+"',"+salary+");";

        Connection con = DriverManager.getConnection(url, userName, password);
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        
       
        System.out.println("no of rows affected "+rows);
        con.close();
	}
	public static void insertUsingpst()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id =  6;
        String name = "Varunika";
        int salary = 300000;
        
        String query = "insert into employee values(?,?,?);";

       Connection con = DriverManager.getConnection(url, userName, password);
       
       PreparedStatement pst = con.prepareStatement(query);
       pst.setInt(1,id);
       pst.setString(2, name);
       pst.setInt(3, salary);
       
       int rows = pst.executeUpdate() ;
       System.out.println("No of Rows Affected "+rows);
       con.close();
	}
	public static void delete()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id =  5;
        
        
        String query = "delete from employee where id= ?" ;

        Connection con = DriverManager.getConnection(url, userName, password);
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1,id);
        
        int rows = pst.executeUpdate() ;
        System.out.println("no of rows affected "+rows);
        con.close();
	}
	public static void update()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id =  1;
        
        
        String query = "update  employee set salary = 15000 where id= ?" ;

        Connection con = DriverManager.getConnection(url, userName, password);
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1,id);
        
        int rows = pst.executeUpdate() ;
        System.out.println("no of rows affected "+rows);
        con.close();
	}
	
	public static void sp()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
       
        Connection con = DriverManager.getConnection(url, userName, password);
        CallableStatement cst = con.prepareCall("{call GetEmp()}");
        ResultSet rs=cst.executeQuery();
        
        while(rs.next()) {
            System.out.println("Id is "+rs.getInt(1));
            System.out.println("Name is "+rs.getString(2));
            System.out.println("Salary is "+rs.getInt(3));}
        
        con.close();
	}
	
	public static void sp2()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id = 3;
        
        Connection con = DriverManager.getConnection(url, userName, password);
        CallableStatement cst = con.prepareCall("{call GetEmpId(?)}");
        cst.setInt(1, id);
        ResultSet rs=cst.executeQuery();
        
        while(rs.next()) {
            System.out.println("Id is "+rs.getInt(1));
            System.out.println("Name is "+rs.getString(2));
            System.out.println("Salary is "+rs.getInt(3));}
        
        con.close();
	}
	
	public static void sp3()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        int id = 3;
        
        Connection con = DriverManager.getConnection(url, userName, password);
        CallableStatement cst = con.prepareCall("{call GetEmpIdName(?,?)}");
        cst.setInt(1, id);
        cst.registerOutParameter(2, Types.VARCHAR);
        cst.executeUpdate ();
        
        System.out.println(cst.getString(2));
        con.close();
	}
	
	public static void commitdemo()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        String query1 = "update employee set salary = 45000 where id =1";
        String query2 = "update employee set salary = 40000 where id =2";
        
        Connection con = DriverManager.getConnection(url, userName, password);
        con.setAutoCommit(false);
        Statement st = con.createStatement();
        
        int rows1 = st.executeUpdate(query1);  
        System.out.println("rows affected "+rows1);
      
        int rows2 = st.executeUpdate(query2);
        System.out.println("rows affected "+rows2);
        
        if(rows1 >0 && rows2 > 0)
        	con.commit();
        con.close();
	}
	
	public static void batchdemo()throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbc";
        String userName = "root";
        String password = "pass123";
        
        String query1 = "update employee set salary = 40000 where id =1";
        String query2 = "update employee set salary = 40000 where id =2";
        String query3 = "update employee set salary = 40000 where id =3";
        String query4 = "update employee set salary = 40000 where id =4";
        
        Connection con = DriverManager.getConnection(url, userName, password);
        con.setAutoCommit(false);
        Statement st = con.createStatement();
        st.addBatch(query1);
        st.addBatch(query2);
        st.addBatch(query3);
        st.addBatch(query4);
        int res[] = st.executeBatch();
       
        for( int i : res) {
        	if(i >0)
        		continue;
        	else
        		con.rollback();
        }
        con.commit();
        
        
        con.close();
	}

}
