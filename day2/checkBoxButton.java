package week3.day2;

public class checkBoxButton extends Button {
	public void clickCheckButton() {
		System.out.println("The checkbox button is enabled-->CheckboxButtonClass");
	}

	public static void main(String[] args) {
		checkBoxButton ck=new checkBoxButton();
		ck.submit();
		ck.setText();ck.clickCheckButton();
	}
}
