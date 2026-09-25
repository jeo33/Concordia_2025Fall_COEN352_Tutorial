import java.util.HashMap;

public class SlidingWindow {
    public static int maxUniqueInWindow(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int maxUnique = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            while (freq.size() > k) {
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            maxUnique = Math.max(maxUnique, freq.size());
        }

        return maxUnique;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 4, 2, 1};
        System.out.println(maxUniqueInWindow(nums, 2)); // Output: 2
    }
}
