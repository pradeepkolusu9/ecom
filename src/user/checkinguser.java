package user;

import driver.verification;
import ecom.addcart;
import ecom.order_cart;
import ecom.payment;
import ecom.viewingprod;

import java.util.*;
public class checkinguser {
	public void adding() throws Exception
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
			System.out.println("User verified:-->"+uname);
			System.out.println("sucessfull");
			int n=0;
			while(n!=4)
			{
				System.out.println("-------menu------ \n 1.view products \n 2.Add to card \n 3.order cart \n 4.Exit");
				int choi=sc.nextInt();
				switch(choi)
				{
					case 1:
						new viewingprod().view();
					
						break;
					case 2:
						System.out.println("Enter the product id");
						int pids=sc.nextInt();
						boolean check =new viewingprod().addcard(pids);
						if(check)
						{
							System.out.println("Product id exist"+pids);
							 new viewingprod().viewidvalue(pids);
							 //new viewingprod().addcard(pids);
							 new addcart().tablect(uname,pids);	 
						}
						break;
					case 3:
						new order_cart().total(uname);
						new payment().cartempty(uname);
						break;
					case 4:
						n=choi;
						break;
						
				}
			}
		}
		else
		{
			System.out.println("Invalid details try agian");
		}
		
	}

}
