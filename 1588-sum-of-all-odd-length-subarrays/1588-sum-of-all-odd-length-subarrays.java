class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int sum =0;
        for(int i=0;i<n;i++){
            int subSum =0;
            for(int j =i ;j<n;j++){
                subSum += arr[j];
                int length = j - i+1;
                if(length % 2 != 0){
                    sum += subSum;
                }
            }
            
        }
        return sum;
        
    }
}