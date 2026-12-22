import java.util.Scanner;
public class ArrayRotate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter the elements of the array :");

        int [] [] a = new int[3][3];
        int [][] b = new int[3][3];
        int i,j;
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
                b[j][2-i]=a[i][j];
            }
        }
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
                System.out.print(b[i][j]+" ");
            }
            System.out.println(" ");
        }
    
    }
}

    

