package ilkProjem;
import java.util.Scanner;
public class örnek16 {
//Parçalı Fonksiyon örnek 6.27
	public static void main(String[] args) {
		double x,y; 
		Scanner klavye=new Scanner (System.in);
		System.out.print("x noktasını giriniz: ");
		x=klavye.nextDouble();
		if (x<0) y=1; else if((0<=x) && (x<=2)) y=x;
		else if((2<x) && (x<=4)) y=3; else y=4-x;
		System.out.printf("Fonksiyonun x=%.2f noktasındaki değeri=%.2f",x,y);

	}

}
