package week3.day2;

public class Edge extends Browser {
public void takesnap() {
	System.out.println("Take the snap-->EdgeClass");
}
public static void main(String[] args) {
	Edge E =new Edge();
	E.closeBrowser();
	E.takesnap();
}
}
