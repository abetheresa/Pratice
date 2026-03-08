import java.util.HashSet;
import java.util.Set;


//Given a string s, find the length of the longest substring without repeating characters.
public class lengthOfLongestSubstring {
    public static void main(String[] args) {
        String s = " ";
        System.out.println(s.length());
        System.out.println(lengthOfLongestSub("pkewwkew"));
    }
    public static int lengthOfLongestSub(String s) {
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            if (set.contains(s.charAt(i))) {
                set = new HashSet();
                j++;
                i = j;
            }
            set.add(s.charAt(i));
            maxLength = Math.max(maxLength, set.size());
        }
        return maxLength;
    }
}