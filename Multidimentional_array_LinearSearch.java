import java.util.Arrays;
import java.util.Scanner;

public class Multidimentional_array_LinearSearch {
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

        System.out.println("Enter the element to be Search");
        int target = sc.nextInt();

        int[] ans = search( arr,target);

        System.out.println(Arrays.toString(ans));

    }

    static int[] search(int[][] arr,int target){
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                 if (arr[i][j]==target){
                     return new int[] {i,j};
                 }
            }
        }

        return new int[]{-1,-1};
    }
}
