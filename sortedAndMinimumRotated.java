class sortedAndMinimumRotated {
    public static int findMin(int[] arr) {
        // code here
        int n=arr.length;
        int low=0;
        int high=n-1;
        int ans=Integer.MAX_VALUE;
         while(low<=high){
            int mid=low+(high-low)/2;
            // for sorted left half
            if(arr[low]<=arr[mid]){
                ans=Math.min(ans,arr[low]);
                low=mid+1;
            }
            else{
                ans=Math.min(ans,arr[mid]);
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2};
        int res=findMin(arr);
        System.out.println(res);

    }
}
