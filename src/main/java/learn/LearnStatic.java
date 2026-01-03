//package learn;
//
//public class LearnStatic {
//
//	 static int a=10;
//	public  static void displayName()
//{
//		System.out.println(a);}
//	
//	public static void main(String[] args) {
//		
//	LearnStatic.
//	displayName();
//	}
//}

package learn;

import java.util.Arrays;

public class LearnStatic{
	public static void main(String[] args) {
		int[] a= new int[0];
		a[0]=10;a[1]=20;a[2]=30;a[3]=40;
		
		
		System.out.println(Arrays.toString(a));
	}
}