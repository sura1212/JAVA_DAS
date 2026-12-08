import java.util.Scanner;

public class Complexity20 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int smaller=arr[0];
       for(int i=0; i<=arr.length-1; i++){
        if(smaller>arr[i]){
            smaller=arr[i];
        }
       }
       System.out.println("smaller="+smaller);
    }
    
}
