class Solution {
    public int lengthOfLongestSubstring(String s) {
       Set<Character> h = new HashSet<>();
       int max = 0;
       int left = 0 , right = 0;
       while(right < s.length()){
        if(!h.contains(s.charAt(right))){
            h.add(s.charAt(right));
            max = Math.max(max , right - left + 1);
            right++;
        }
        else{
            h.remove(s.charAt(left));
            left++;
        }
       }
       return max;
    }
}