package ilkProjem;
import java.util.Scanner;
public class örnek18 {
	// Tamsayı testi örnek6.39
	public static void main(String[] args) {
		double s; 
		Scanner klavye=new Scanner (System.in);
		System.out.print("Bir sayı giriniz: "); 
		s=klavye.nextDouble();
		if (s==(int)s) 
			System.out.print("Tamsayı");
		else 
			System.out.print("Tamsayı değil");	

	}

}
