class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int sec = -1;
        int max = -1;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch >='0' && ch <= '9'){
                int dig = ch -'0';
                if(dig > max){
                     sec = max;
                     max = dig;

                }
                if(dig < max && dig > sec){
                    sec = dig;
                }
               
            }
        }
        return sec;
    }
}