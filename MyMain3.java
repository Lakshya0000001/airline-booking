import java.util.*;
public class MyMain3 {
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.println("enter length");
		int length = input.nextInt();
		System.out.println("enter width");
		int width = input.nextInt();
		int area = length * width;
		System.out.println("Area is:" +area);
	}
}
