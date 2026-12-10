package ilkProjem;
import java.util.Scanner;
public class örnek17 {
	// İdeal kilo örnek 6.31
	public static void main(String[] args){ 
	double b,ik; 
	Scanner klavye=new Scanner (System.in);
	System.out.print("Boyunuzu giriniz (cm): "); 
	b=klavye.nextDouble() ;
	System.out.print("Cinsiyetiniz [1-Erkek / 2-Kadın]: ");
	int c=klavye.nextInt() ;
	if (c==1) ik=50+2.3* (b/2.54-60); 
	else ik=45.5+2.3* (b/2.54-60);
	System.out.printf("\nİdeal kilonuz (kg): %.2f\n",ik); }}
	


