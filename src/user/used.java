package user;

import java.util.Objects;

public class used {
	private String uname;
	private String email;
	private long contact;
	private String password;
	private String conformpw;
	private char gender;
	public used(String uname, String email, long contact, String password, String conformpw, char gender) {
		//super();
		this.uname = uname;
		this.email = email;
		this.contact = contact;
		this.password = password;
		this.conformpw = conformpw;
		this.gender = gender;
	}
	
	public used(String uname)
	{
		//super();
		this.uname=uname;
		//this.password=password;
	}
	public used(String password,String conformpw)
	{
		this.password=password;
		this.conformpw=conformpw;
	}

	public used()
	{
		
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConformpw() {
		return conformpw;
	}
	public void setConformpw(String conformpw) {
		this.conformpw = conformpw;
	}
	public char getGender() {
		return gender;
	}
	public void setGender(char gender) {
		this.gender = gender;
	}
	@Override
	public int hashCode() {
		return Objects.hash(conformpw, contact, email, gender, password, uname);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		used other = (used) obj;
		return Objects.equals(conformpw, other.conformpw) && contact == other.contact
				&& Objects.equals(email, other.email) && gender == other.gender
				&& Objects.equals(password, other.password) && Objects.equals(uname, other.uname);
	}
	
}
