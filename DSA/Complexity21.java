public class Complexity21 {
    public static void main(String[] args) {
        int[] arr={-1,2,3,-4,5,-6};
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>=0){
                System.out.println("positive="+arr[i]);
            }
            else{
                System.out.println("-ve="+arr[i]);
            }
        }
    }
    
}
