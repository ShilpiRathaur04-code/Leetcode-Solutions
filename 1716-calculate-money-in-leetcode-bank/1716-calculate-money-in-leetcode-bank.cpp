class Solution {
public:
    int totalMoney(int n) {
        int sum = 0;
        int w = n/7;
        int d = n%7;
        for(int i=0;i<w;i++){
            for(int j = 0;j<7;j++){
                sum += i+j+1;
            }

        }
        for(int i= 0;i< d;i++){
            sum += i+1+w;
        }
        return sum;
        
    }
};