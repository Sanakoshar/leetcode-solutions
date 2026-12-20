import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long maxSum = 0, minSum = 0;

        Stack<Integer> stack = new Stack<>();

        // Sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();

                maxSum += (long) nums[mid] *
                          (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // Sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();

                minSum += (long) nums[mid] *
                          (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        return maxSum - minSum;
    }
}