import java.util.Arrays;
import java.util.HashMap;

public class TwoSumK {
    public static int[] twoSum(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complemnt = target - nums[i];

            if (map.containsKey(complemnt)) {
                return new int[]{map.get(complemnt),i};
            }

            map.put(nums[i],i);

        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int arr[] = {4,3,8,1,3,7,3,2,1};

        System.out.println("\nTwo Sum....................target");
        System.out.println(Arrays.toString( twoSum(arr, 14)));
    }
}
