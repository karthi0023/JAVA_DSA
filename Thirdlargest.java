import java.util.Arrays;
class Third {
   void findthirdvalue(int a[]){
         int frist=Integer.MIN_VALUE;
         int second=Integer.MIN_VALUE;
         int there=Integer.MIN_VALUE;
         for(int num:a){
             if(num>frist){
                 there=second;
                 second=frist;
                 frist=num;
             }
             if(num>second && num!=frist){
                there=second;
                second=num;
             }
             if(num>there&&num!=frist&&num!=second){
                         there=num;
             }
         }
         System.out.println(there);
   }
    
}
public class Thirdlargest {
    public static void main(String [] arg){
        int arr[]={2,7,1,5,3,6,9};
        Arrays.sort(arr);
        System.out.println(arr[arr.length-3]);
        // Third a=new Third();
        // a.findthirdvalue(arr);
    }
}
