package Login_Package;

class Contain {	
	public String Fname;
	public String Mname;
	public String Lname;
	public String Gender;
	public String Email;
	public String Mobile;
	public String[] User = new String[100];
	public String[] Password = new String[100];

	public void Memo(String FirstN,String MiddleN,String LastN,String Imail,String Contact,String Uname[],String Pass[], String Gen) {
		Fname=FirstN;
		Mname=MiddleN;
		Lname=LastN;
		Gender=Gen;
		Email=Imail;
		Mobile=Contact;
		for(int i=0;i<User.length;i++) {
			User[i]=Uname[i];
			Password[i]=Pass[i];
			if (User[i]==null||Password[i]==null)
			break;
		}
	}
}
public class Form {
	public static void Box(String FirstN,String MiddleN,String LastN,String Imail,String Contact,String Uname[],String Pass[], String Gen) {
	Contain con=new Contain();
	con.Memo(FirstN,MiddleN,LastN,Imail,Contact,Uname,Pass,Gen);
	}
	
}
