public class Complexity3 {
    
    public static void main(String[] args) {
        int[] arr={12,3,4,5,7};
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[0]<arr[i]){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}
