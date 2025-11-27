import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of an array");
        int n =  sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of an array");

        for(int i =0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target value to be Search");
        int target = sc.nextInt();

        System.out.println("Target value will be placed at index: "+search(arr,target));
    }

        static int search(int[] arr, int target){

        if(arr.length==0){
            return -1;
        }

            for (int i = 0; i < arr.length; i++) {
                  if (arr[i] == target){
                      return i;
                  }
            }


        return -1;
        }


}