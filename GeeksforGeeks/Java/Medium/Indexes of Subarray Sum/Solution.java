import java.util.ArrayList;

class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        ArrayList<Integer> result = new ArrayList<>();
        int start = 0;
        long currentSum = 0;

        for (int end = 0; end < arr.length; end++) {
            currentSum += arr[end];

            // Shrink window from the left while sum is greater than target
            while (currentSum > target && start <= end) {
                currentSum -= arr[start];
                start++;
            }

            // Check if we found the target sum
            if (currentSum == target && start <= end) {
                result.add(start + 1); // 1-based left index
                result.add(end + 1);   // 1-based right index
                return result;
            }
        }

        result.add(-1);
        return result;
    }
}
