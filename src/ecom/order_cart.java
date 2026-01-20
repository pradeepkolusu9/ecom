package ecom;

import java.math.BigDecimal;
import java.sql.*;

public class order_cart {

    public void total(String uname) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ecom?",
            "root",
            "root"
        );

        CallableStatement cs =
            c.prepareCall("{ CALL pricecalulatiin(?, ?) }");

        cs.setString(1, uname);                 // IN
        cs.registerOutParameter(2, Types.DECIMAL); // OUT

        cs.execute();

        // First result set (products)
        ResultSet rs = cs.getResultSet();
        while (rs.next()) {
            System.out.println(
                rs.getString("pname") + " | " +
                rs.getBigDecimal("price"+" | ")
            );
        }

        // OUT parameter
        BigDecimal total = cs.getBigDecimal(2);
        System.out.println("Total Price: " + total);
        new payment().cod(total);
        
        

        rs.close();
        cs.close();
        c.close();
    }
}
