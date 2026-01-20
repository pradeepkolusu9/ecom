package user;

import java.sql.SQLException;
import java.util.*;

import driver.verification;

public class newuser {
	public void ur() throws ClassNotFoundException, SQLException
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the username");
		String uname=sc.nextLine();
		String password,conformpw,email;
		char gender;
		long contact;
		
		used u = new used(uname);
		boolean f=new verification().namev(u);
		
		if(f)
		{
			System.out.println("User name already exist change name or email-->"+uname);
		}	
		else
		{
			System.out.println("username-available");
		}
		if(!f)
		{
			System.out.println("Enter the email:");
			email=sc.next();
			System.out.println("Enter the contact:");
			contact=sc.nextLong();
			System.out.println("Enter the password:");
			password=sc.next();
			System.out.println("please conform the  password:");
			conformpw=sc.next();
			System.out.println("please conform the geneder");
			gender=sc.next().charAt(0);
			System.out.println(email+" "+contact+" "+password+" "+conformpw+" "+gender);
			used u1 = new used(uname,email,contact,password,conformpw,gender);
			new verification().addNewUser(u1);
		}
	}

}
