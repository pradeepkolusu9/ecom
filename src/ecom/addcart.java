package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class addcart {
	public void tablect(String uname,int pids) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="insert into cart(id,uname)  value(?,?);";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1, pids);
		ps.setString(2, uname);
		int rum = ps.executeUpdate();
		System.out.println("Inserted into cart table"+rum);
		
	}

}
