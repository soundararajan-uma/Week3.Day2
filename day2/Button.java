package week3.day2;

public class Button extends WebElement {
public void submit() {
	System.out.println("The application is submitted--->ButtonClass");
}
public static void main(String[] args) {
	Button b=new Button();
	b.setText();
	b.submit();
	
}
}
