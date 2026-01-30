import java.util.Scanner;
public class Code8 {
       public static void main(String[] args) {
        Scanner sc= new Scanner();
        int P;
        float T;
        float R;
        System.out.println("Enter the value of P=");
        int P=sc.nextInt();
        System.out.println("Enter the value of T=");
        float T=sc.nextfloat();
        System.out.println("Enter the value of R=");
        float R=sc.nextfloat();
        double SI=(P*T*R)/100;
        System.out.println("Simple Interest="+SI);


        
    }
    
}
