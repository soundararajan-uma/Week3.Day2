package week3.day2;

public class TextField extends WebElement {
	public void getText() {
		String s="Get the input Text--.TextFieldClass";
		System.out.println(s);
	}
public static void main(String[] args) {
	TextField f= new TextField();
	f.getText();
	f.click();
}
}
