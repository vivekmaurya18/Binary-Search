class smallestDivisorGivenThreshold{
    public static int smallest(int[] arrs, int threshold ){
        int ans=-1;
        int low = 1;
        int high = Integer.MIN_VALUE;

        for (int arr : arrs) {
            high = Math.max(high, arr);
        }
        while(low<=high){
            int mid=low+(high-low)/2;

            int result=sumOfDay(arrs,mid);

            if(sumOfDay(arrs,mid)<=threshold){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            } 
        }
        return ans;
    }
    public static int sumOfDay(int[] arrs, int divisor) {

        int sum = 0;

        for (int arr : arrs) {
            sum += (arr + divisor - 1) / divisor;
        }

        return sum;
    }
    public static void main(String[] args) {
        int[] arr={1,2,5,9};
        int threshold=6;
        System.out.println(smallest(arr, threshold));
    }
}