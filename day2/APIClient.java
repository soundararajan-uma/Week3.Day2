package week3.day2;

public class APIClient extends Radiobutton{
public void sendRequest(String ep) {
	System.out.println(ep);
	super.selectRadioButton();
}
public void sendRequest(String ep,String rb,boolean rs) {
	
	System.out.println("Request the Body: " + rb);
	System.out.println("Request the status: "+ rs);
}
public static void main(String[] args) {
	APIClient api= new APIClient();
	api.sendRequest("Endpoint");
	api.sendRequest("Endpoint", "RequestBody", true);
	
}
}
