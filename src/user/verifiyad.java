package user;
import driver.verification;
import ecom.AdminProdu;
import ecom.products;

import java.sql.SQLException;
import java.util.*;
	public class verifiyad {
		public void adding() throws ClassNotFoundException, SQLException
		{	
			Scanner sc = new Scanner(System.in);
			System.out.println("enter the username");
			String uname=sc.nextLine();
			used u = new used(uname);
			boolean f=new verification().namev(u);
			System.out.println("enter the password");
			String password=sc.nextLine();
			used u1=new used(password,password);
			boolean pass1=new verification().pass(u1);
			
			if(pass1)
			{
				System.out.println("admin Verified--->"+uname);
				System.out.println("----------Admin Functions-------------");
				System.out.println("1.To Add details");
				System.out.println("2.To Delete details");

				int choice= sc.nextInt();
				switch(choice)
				{
					case 1:
						System.out.println("enter the product_id:");
						int pid=sc.nextInt();
						System.out.println("enter the product_name:");
						String pname=sc.next();
						sc.nextLine();
						System.out.println("enter the product_price:");
						double  price=sc.nextDouble();
						System.out.println("enter the catogories:");
						String cat =sc.next();
						products p=new products(pid,pname,price,cat);
						new AdminProdu().addp(p);
						break;
					case 2:
						System.out.println("--------Deletion--------");
						System.out.println("enter the product_id:");
						int pid1=sc.nextInt();
						products p2=new products(pid1);
						new AdminProdu().Deletep(p2);
						
						break;
				}
				
			}	
			else
			{
				System.out.println("Invalid details try agian");
			}
			
		}

}