class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int st = 0;
        int rt = 0;
        while(st < n && rt < m){
            if(nums1[st] == nums2[rt]){
                return nums1[st];
            }else if(nums1[st] < nums2[rt]){
                st++;
            }else{
                rt++;

            }
        }
        return -1;
        

        
        
    }
}