
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform all operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            // Find old value's index
            int index = map.get(oldValue);

            // Replace the number
            nums[index] = newValue;

            // Update HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
