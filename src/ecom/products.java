package ecom;

public class products {
	private int id;
	private String pname;
	private double price;
	private String categories;
	public products(int id, String pname, double price, String categories) {
		//super();
		this.id = id;
		this.pname = pname;
		this.price = price;
		this.categories = categories;
	}
	
	public products(int id)
	{
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getCategories() {
		return categories;
	}
	public void setCategories(String categories) {
		this.categories = categories;
	}
	@Override
	public String toString() {
		return "products [id=" + id + ", pname=" + pname + ", price=" + price + ", categories=" + categories + "]";
	}
	

}
