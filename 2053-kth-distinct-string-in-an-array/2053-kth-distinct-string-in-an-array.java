class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length; // 1. () hata diya
        int distinctCount = 0;

        for (int i = 0; i < n; i++) {
            boolean isDistinct = true;
            for (int j = 0; j < n; j++) {
                if (i != j && arr[i].equals(arr[j])) {
                    isDistinct = false;
                    break; 
                }
            }
            if (isDistinct) {
                distinctCount++;
                if (distinctCount == k) {
                    return arr[i];
                }
            }
        }

        return ""; 
    }
}