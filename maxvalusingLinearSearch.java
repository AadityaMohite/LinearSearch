import java.util.Scanner;

public class maxvalusingLinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an array");
        int n = sc.nextInt();


          int[] arr = new int[n];

        System.out.println("Enter the elements of an array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("maximum value is : "+ max(arr));

    }

    static int max(int[] arr){
        if (arr.length == 0){
            return -1;
        }

        int max = arr[0];

        for (int x : arr) {

            if (x>max){
                max = x;
            }
        }

        return max;

    }
}
