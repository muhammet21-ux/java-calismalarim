package ilkProjem;
import java.util.Scanner;
public class örnek8 {
	// Toplamlar örnek 6.21
	public static void main(String[] args) {

int i,n; float t1=0,t2=0,t3=0;
Scanner klavye=new Scanner (System.in);
System.out.print("Pozitif tamsayı giriniz: "); n=klavye.nextInt();
for(i=1;i<=n;i++) t1+=i;
for(i=1;i<=n;i+=2) t2+=i;
for (i=2;i<=n;i+=2) t3+=i;
System.out.println("\n1 den "+n+"'e kadar sayıların toplamı: "+t1);
System.out.println("1 den "+n+"'e kadar tek sayıların toplam1: "+t2);
System.out.println("1 den "+n+"'e kadar çift sayıların toplam1: "+t3);

	}

}
