package week3.day2;

public class BasePage {
	//Creating method findElement
	
public void findElement() {
	System.out.println("Inspect the element");
}
//Creating method clickElement
public void clickElement() {
	System.out.println("Click the Element");
}
//Creating method enterText
public void enterText() {
	System.out.println("Enter the text");
}
//Creating method performCommonTasks
public void performCommonTasks() {
	System.out.println("Perform the login action");
}
public static void main(String[] args) {
	BasePage bp=new BasePage();
	bp.performCommonTasks();
}
}
