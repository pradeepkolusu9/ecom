package ecom;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class AdminProdu {
	public void addp(products p) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String q="insert into products(id,pname,price,categories) values(?,?,?,?);";
		PreparedStatement ps = c.prepareStatement(q);
		ps.setInt(1, p.getId());
		ps.setString(2, p.getPname());
		ps.setDouble(3, p.getPrice());
		ps.setString(4, p.getCategories());
		int row = ps.executeUpdate();
		System.out.println(row);
	}
	public void Deletep(products p) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/ecom?";
		Connection c = DriverManager.getConnection(url,"root","root");
		Statement st = c.createStatement();
		String q="call deletid(?)";
		PreparedStatement ps = c.prepareStatement(q);
		ps.setInt(1, p.getId());
		int row = ps.executeUpdate();
		System.out.println(row);
	}
}
