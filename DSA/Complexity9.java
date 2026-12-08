public class Complexity9 {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,2,3};
        boolean duplicate;
        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    duplicate=true;
                    break;
                
                }
            }
            if(duplicate= true){
                System.out.println("the array as the duplicate elem");
                break;
            }
            else{
                System.out.println("the array no duplicate elem");
                break;
            }
    }
    
}
}