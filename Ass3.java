
import java.util.Scanner;

public class Ass3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("No of elements : ");
        int len = sc.nextInt();
        int arr[]=new int[len];
        System.out.print("Enter Element : ");
        for (int i = 0;i<len;i++) {
            arr[i]=sc.nextInt();
        }
        display(arr);
        min(arr);
        max(arr);
        sum(arr,len);
        System.out.print("Enter Element to be searched : ");
        int x = sc.nextInt();
        search(arr,x);
    }
    public static void display(int arr[])
    {
        System.out.print("Entered elements : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+"  ");
        }
        System.out.println();
    }
    public static void min(int arr[]) {
        int min =arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]>arr[i+1])
            {
                min = arr[i+1];
            }
        }
        System.out.println("Minimum element : "+min);

    }
    public static void max(int arr[]) {
        int max =arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]<arr[i+1])
            {
                max = arr[i+1];
            }
        }
        System.out.println("maximum element : "+ max);
        
    }
    public static void sum(int arr[],int len) {
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum+arr[i];
        }
        System.out.println("Sum of elements : "+sum);
        System.out.println("Average of elements : "+sum/len);
    }

    public static void search(int arr[],int x)
    {
        Boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x)
            {
                flag = true;
                System.out.println("Element found at index "+(i+1));
            }
        }
        if (flag = false) {
            System.out.println("Element not Found ");
        }
    }
    
}
