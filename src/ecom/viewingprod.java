package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class viewingprod {

	public void view() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="select * from products;";
		PreparedStatement ps = c.prepareStatement(query);
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getObject(1)+"|"+ rs.getObject(2)+"|"+rs.getObject(3)+"|"+rs.getObject(4));
		}
	}
	
	public boolean addcard(int pids) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="call product_id(?);";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1, pids);
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		if(pids==rs.getInt("id"))
		{
			return true;
		}
		return false;
	}
	public void viewidvalue(int pids) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="select * from products where id=?;";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1,pids);
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getObject(1)+"|"+ rs.getObject(2)+"|"+rs.getObject(3)+"|"+rs.getObject(4));
		}
	}
	/*/public int  cart(int pids) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String query="select id  from products where id=?;";
		PreparedStatement ps = c.prepareStatement(query);
		ps.setInt(1,pids);
		ResultSet rs = ps.executeQuery();
		int carti=0;
		while(rs.next())
		{
			carti=rs.getInt("id");
		}
		return carti;
	}*/
}
