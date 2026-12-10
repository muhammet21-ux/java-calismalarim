package ödevler;
import java.util.Scanner;
public class  örnek1{
//üçgenalanı1 örnek61
	public static void main(String[] args) {
		// TODO Auto-generated method stub
double a,h,alan;
Scanner klavye=new Scanner (System.in);
System.out.print("Kenar uzunluğunu giriniz (cm):");
a=klavye.nextDouble();
System.out.print("Yüksekliği giriniz  (cm): "); 
h=klavye.nextDouble();
alan=a*h/2 ; 
System.out.printf("\nÜçgenin alanı  (cm2): %.2f", alan);
	}

}
