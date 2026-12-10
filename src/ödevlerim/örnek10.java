package ilkProjem;
import java.util.Scanner;
public class örnek10 {
	// Birinci dereceden denklemin kökü örnek6.23
	public static void main(String[] args) {
	double a,b,c,x; 
	Scanner klavye=new Scanner (System.in);
	System.out.println("ax+b=c");
	System.out.print("a katsayısı: ");
	a=klavye.nextDouble();
	System.out.print("b katsayısı: ");
	b=klavye.nextDouble();
	System.out.print("c katsayısı: ");
	c=klavye.nextDouble(); x=(c-b)/a;
	System.out.printf("\n%.2fx+%.2f=%.2f denkleminin kökü:%.3f",a,b,c,x);}

		

	}


