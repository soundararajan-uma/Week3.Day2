package week3.day2;

public class Radiobutton extends Button {
public void selectRadioButton(){
	System.out.println("The RadioButton is selected-->RadioButtonClass");
}
public static void main(String[] args) {
	Radiobutton rb=new Radiobutton();
	rb.submit();
	rb.click();
	rb.selectRadioButton();
}
}
