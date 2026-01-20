package driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import user.used;

public class verification {
	public boolean namev(used u) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String q="call verifyname(?);";
		PreparedStatement ps = c.prepareStatement(q);
		ps.setString(1,u.getUname());
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			if((rs.getObject(1).equals(u.getUname())) || (rs.getObject(2).equals(u.getUname())))
			{
				return true;
			}
		}
		return false;
		
	}
	public boolean pass(used u) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String q="call verifypassword(?);";
		PreparedStatement ps = c.prepareStatement(q);
		ps.setString(1,u.getPassword());
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			if((rs.getObject(1).equals(u.getPassword())) || (rs.getObject(2).equals(u.getConformpw())))
			{
				return true;
			}
		}
		return false;
	}
	public void  addNewUser(used u) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String q="insert into used(uname,email,contact,password,conformpw,gender) values(?,?,?,?,?,?);";
		PreparedStatement ps = c.prepareStatement(q);
		ps.setString(1,u.getUname());
		ps.setString(2,u.getEmail());
		ps.setLong(3,u.getContact());
		ps.setString(4,u.getPassword());
		ps.setString(5,u.getConformpw());
		ps.setString(6,String.valueOf(u.getGender()));
		//ps.setString(1,u.getUname());
		int rows = ps.executeUpdate();
		System.out.println(rows);
	
	}
	

}
