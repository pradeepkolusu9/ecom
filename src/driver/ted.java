package driver;
import java.util.*;

import user.checkinguser;
import user.newuser;
import user.used;
import user.verifiyad;

public class ted {
	
	public static void main(String[] args) throws Exception {
		System.out.println("-----welcome-----");
		Scanner sc = new Scanner(System.in);
		System.out.println("1.To user login ");
		System.out.println("2.To admin login ");
		System.out.println("3.To new users login ");
		System.out.println("-----------------");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
				new checkinguser().adding();
				break;
			case 2:
				new verifiyad().adding();
				
				break;
			case 3:
				new newuser().ur();
		}
		
	}

}
