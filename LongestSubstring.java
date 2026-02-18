import java.util.HashSet;

public class LongestSubstring {
    public static int lengthOfLongestSubstring(String s){
        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLEngth = 0;

        for(int right = 0; right < s.length(); right++){
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLEngth = Math.max(maxLEngth, right - left + 1);
        }

        return maxLEngth;
    }

    public static void main(String[] args) {
        String s = "abcabcabc";
        System.out.println(lengthOfLongestSubstring(s));
    }
}
