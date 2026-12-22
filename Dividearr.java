import java.util.Scanner;

public class Dividearr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a={
            {3,4},
            {7,8}
        };
        int[][] b={
            {5,2},
            {4,3}
        };

        int[][] c = new int[2][2];
        int i,j;
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
                c[i][j]=a[i][j]/b[i][j];
            }
        }
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
                System.out.print(c[i][j]+" ");
        }
        System.out.println(" ");
    }
  }
}