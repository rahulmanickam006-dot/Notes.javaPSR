import java.util.Scanner;

public class toCount {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("[");
        for(int n=2;n<=100;n++){
            int c = 0;
            for(int i=1;i<=n;i++){
                if(n%i==0){
                    c++;
                }
            }
            if(c==2){
                if(count%2==0 && count!=0){
                    System.out.println("]");
                    System.out.print("[");

                }
                if (count%2 ==1){
                    System.out.print(",");
                }
                System.out.print(n);
                count++;
            }
        }
        System.out.println("]");
        sc.close();
          
    }
    
}
