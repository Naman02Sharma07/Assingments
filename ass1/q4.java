package Assingments.ass1;

public class q4 {
    public static void main(String[] args) {
        int rows = 7;
        int [][] arr = new int[rows][rows];

        for(int i=0; i<rows; i++) {
            for(int j=0; j<=i; j++) {
                if(j==0 || j==i) arr[i][j] = 1;
                else {
                    arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
                }
            }
        }

        for(int i=0; i<rows; i++) {
            for(int j=0; j<rows-i-1; j++) {
                System.out.print(" ");
            }
            for(int j=0; j<=i; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
