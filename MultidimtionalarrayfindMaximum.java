import java.util.Scanner;

public class MultidimtionalarrayfindMaximum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an Rows");
        int row = sc.nextInt();

        System.out.println("Enter the size of Columns");
        int coloumn = sc.nextInt();

        int[][]  arr = new int[row][coloumn];

        System.out.println("Enter the elements of an array");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }

        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Maximum Value will be: "+max(arr));
    }

    static int max(int[][] arr){
        int max = arr[0][0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j]>max){
                    max = arr[i][j];
                }
            }
        }

        return max;

    }


}
