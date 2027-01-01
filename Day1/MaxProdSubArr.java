
class Solution {
    public int maxProduct(int[] nums) {

        int maxProduct = nums[0];
        int minProduct = nums[0];

        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {

            // Swap when the current number is negative
            if (nums[i] < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            // Update maximum and minimum products
            maxProduct = Math.max(nums[i], maxProduct * nums[i]);

            minProduct = Math.min(nums[i], minProduct * nums[i]);

            // Update overall maximum product
            ans = Math.max(ans, maxProduct);
        }

        return ans;
    }
}
