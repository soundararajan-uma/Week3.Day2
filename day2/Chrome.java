package week3.day2;

public class Chrome extends Browser {
public void openIncognito() {
	System.out.println("OpenIncognito is open-->chromeclass");
	
}
public static void main(String[] args) {
	Chrome C= new Chrome();
	C.openURL();
	C.openIncognito();
}

}
