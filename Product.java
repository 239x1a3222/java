package day1;

public class Product {
	String ProName;
	int price;
	int Gst;
	int discount;
	double quantity;
	public static void main(String[] args) {
		Product s= new Product();
		s.ProName = "pen";
		s.price=10;
		s.Gst=20;
		s.discount=5;
		s.quantity=100.0;
		System.out.println("product name:"+s.ProName);
		System.out.println("product price is:"+s.price);
		System.out.println("product Gst:"+s.Gst);
		System.out.println("product discount:"+s.discount);
		System.out.println("product quantity:"+s.quantity);
		
		

	}

}
