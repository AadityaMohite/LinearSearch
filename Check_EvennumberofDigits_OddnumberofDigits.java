import java.util.Scanner;

public class Check_EvennumberofDigits_OddnumberofDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of an array");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of an array");
        for (int i = 0; i < arr.length; i++) {
             arr[i] = sc.nextInt();
        }


        Check(arr);

    }

       static  void Check(int[] arr){
           for(int i =0; i<arr.length;i++){
               int num = arr[i];
               int count =0;

               while(num>0){

                    num = num/10;

                   count = count + 1;


               }
               if (count%2==0){
                   System.out.println(arr[i]+" Even number of digits");

               }
               else{
                   System.out.println(arr[i]+" Odd Number of digits");
               }

           }

       }
}
