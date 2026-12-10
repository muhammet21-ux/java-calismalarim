package ilkProjem;
import java.util.Scanner ;
public class örnek11 {
// 2.dereceden denklemin kökleri örnek 6.25
	public static void main(String[] args) {
		double a,b,c,d,x1,x2;
	Scanner klavye=new Scanner (System.in);
	System.out.println("Ax^2+Bx+C=0");
	System.out.print("A= ");a=klavye.nextDouble();
	System.out.print("B= ");b=klavye.nextDouble() ;
	System.out.print("C= ");c=klavye.nextDouble(); d=b*b-4*a*c;
	if (d>0){ 
	System.out.println("\nGerçel kökler vardır:");
	x1=(-b-Math.sqrt (d)) / (2*a);x2=(-b+Math.sqrt(d))/(2*a);
	System.out.printf("Kökler: %.2f\t%.2f",x1,x2); }
	else if (d==0){ 
	System.out.println("\nKatlı kök vardır:"); x1=-b/ (2*a);
	System.out.printf("Katlı kök: %.2f",x1); }
	else System.out.println("\nSanal kökler vardır.");

	}

}
