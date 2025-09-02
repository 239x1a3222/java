package day1;

public class Global {
	String StdName;
	int Stdid;
	static String CollegeName;
	public static void main(String[] args) {
		Global S1=new Global();
		S1.StdName="smith";
		S1.Stdid=100;
		CollegeName="GPREC";
		System.out.println(CollegeName);
		System.out.println("name:"+S1.StdName);
		System.out.println("register name:"+S1.Stdid);

	}

}
