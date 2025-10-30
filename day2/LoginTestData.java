package week3.day2;

public class LoginTestData extends TestData{
public void  enterUsername() {
	System.out.println("Enter the Username:-->LoginTestDataclass");
}
public void enterPassowrd() {
	System.out.println("Enter the Passowrd:-->LogintestdataClass");
}
public static void main(String[] args) {
	LoginTestData l=new LoginTestData();
	l.navigatetoHomePage();
	l.enterCredentials();
	l.enterUsername();
	l.enterPassowrd();
}
}
