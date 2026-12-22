public class ArrayInverse {
    public static void main(String[] args){
        int [][] a = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int [][] b = new int[3][3];
        int i,j;
        for(i=0;i<a.length;i++){
            for(j=0;j<a[0].length;j++){
                b[j][i]=a[i][j];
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
