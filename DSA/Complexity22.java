public class Complexity22 {
    public static void main(String[] args) {
        int[] arr1={1,2,3,4,5};
        int[] arr2={5,4,3,2,1};
         for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                System.out.println("(" + arr1[i] + ", " + arr2[j] + ")");
            }
    }
    
}
}
