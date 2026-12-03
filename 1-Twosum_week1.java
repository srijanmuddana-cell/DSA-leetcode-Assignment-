import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Store value -> index
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check if the matching number was already visited
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }

            // Record the current number and its index
            seen.put(nums[i], i);
        }

        // Fallback (guaranteed to find a solution per problem constraints)
        return new int[]{};
    }
}