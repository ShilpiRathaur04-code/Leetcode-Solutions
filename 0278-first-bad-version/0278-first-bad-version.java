/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int st = 1;
        int r = n;
        while(st < r){
            int mid = st+(r - st)/2;
            if(isBadVersion(mid)){
                r = mid;
            }else{
                st  = mid+1;
            }
        }
        return st;
        
    }
}