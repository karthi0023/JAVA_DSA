import java.util.*;

public class Searchelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = { 2, 3, 4, 5, 6, 7, 8, 9 };
        System.out.println("Enter number");
        int user = sc.nextInt();
        for (int i=0;i<arr.length;i++) {
              if(arr[i]==user){
                System.out.println(i);
              }
        } 
    }
}
