package ecom;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class payment {
	public void cod(BigDecimal total)
	{
		System.out.println("Order has been placed \n Amount to be paid "+ total);
	}
	public void cartempty(String uname) throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecom?","root","root");
          String query="call Deleting(?)";
          PreparedStatement ps = c.prepareStatement(query);
          ps.setString(1, uname);
	}
}
