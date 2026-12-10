package ilkProjem;
import java.util.Scanner;
public class örnek19 {
	// Denklem 3 örnek 6.40
	public static void main(String[] args) {
		int b, k=0; 
		System.out.println("a^3-a^2=b");
		Scanner klavye=new Scanner (System.in);
		System.out.print("b= "); 
		b=klavye.nextInt() ;
		for (int a=1;a<=99;a++)
		if((a*a*a-a*a)==b) {
		System.out.println("\na= "+a);k=1;break; }
		if (k==0) System.out.println("0-100 arasında öyle bir tamsayı yoktur.");

	}

}
