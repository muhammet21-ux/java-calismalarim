package ilkProjem;
import java.util.Scanner;
//Kombinasyon
public class örnek9 {
public static void main(String[] args)
{ float f1=1,f2=1,f3=1,k;
int n,r; Scanner klavye=new Scanner (System.in);
System.out.print("n= "); n=klavye.nextInt();
System.out.print("r= "); r=klavye.nextInt();
for (int i=1;i<=n;i++) {f1*=i; if(i<=r) f2*=i; if(i<=n-r) f3*=i;
k=f1/(f2*f3); System.out.println("\nSonuc= "+k); }
}
}

		






