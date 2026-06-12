










import java.util.Scanner;

public class AbsoluteValue {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		
		n = (n>=0 ? n : -n);
		
		//if(n>=0)
		//{
		  // System.out.println(n);
		//}
		//else {
			//  System.out.println(n* -1);
		//}
		System.out.println(n);
		
		
	}

}
