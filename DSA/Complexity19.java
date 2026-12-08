public class Complexity19 {
    public static void main(String[] args) {
         int[] arr={1,2,3,4,5};
         int  greater=2;
         int count=0;
         for(int i=0; i<=arr.length-1; i++){
            if(arr[i]<greater){
                count=count+1;
                
            }
         }
         System.out.println("count="+count);
    }
    
}
