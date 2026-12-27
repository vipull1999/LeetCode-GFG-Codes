class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        
        int first=0;
        int last=n-1;
        while(first<last){
            int sum = numbers[first]+numbers[last];
            if(sum==target){
                return new int[]{first+1,last+1};
            }
            else if(sum<target){
                first ++;
            }
            else{
                last--;
            }
        }
        return new int[]{-1,-1};

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna