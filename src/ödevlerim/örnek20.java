package ilkProjem;
import java.util.Scanner;
public class örnek20 {
	// Kareler toplamı örnek6.41
	public static void main(String[] args) {
		Scanner klavye=new Scanner (System.in);
		System.out.print("Pozitif tamsayı: ");
		int s=klavye.nextInt();
		System.out.println("\na - b ");
		System.out.println("=====") ;
		for (int a=0;a<=s;a++)
		for(int b=0;b<=s;b++)
		if(a*a+b*b==s) 
		System.out.println(a+"-"+b);

	}

}
