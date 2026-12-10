import java.util.Scanner;
public class Larg {
    public static void main(String[] srila){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a size of Array");
        int n=sc.nextInt();
        System.out.println("Enter elements");
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Max is : "+max);
    }
}
