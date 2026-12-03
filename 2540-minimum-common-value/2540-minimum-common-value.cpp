class Solution {
public:
    int getCommon(vector<int>& nums1, vector<int>& nums2) {
        int n= nums1.size();
        int m= nums2.size();
        int st =0;
        int rt =0;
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
};