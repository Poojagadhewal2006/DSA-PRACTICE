public class TwoPairArraySum {
    public static void main(String[] args) {
    int arr[]={1,3,7,9,11,12};
        int target=10;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length-1; j++) {
                if(target==arr[i]+arr[j]){
                    System.out.println("yes....");
                }
            }
        }
        // System.out.println("No..");
    }
}


