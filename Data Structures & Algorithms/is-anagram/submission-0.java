class Solution {
    public boolean isAnagram(String s, String t) {
        if (s == null || t == null ) { return false; }
        if (s.isEmpty() && t.isEmpty()) { return true; }
        if (s.isEmpty() || t.isEmpty()) { return false; }
        if (s.length() != t.length()) { return false; }

        int n = s.length(); 
        int[] frequency = new int[26];  // O(1) space for all 26 lowercase letters

        // O(n) for adding and subtracting at the same time 
        // Eventually balances to 0 if they are anagrams
        for (int i = 0; i < n; i++) {   
            frequency[s.charAt(i) - 'a']++;
            frequency[t.charAt(i) - 'a']--;
        }

        // O(1) check that frequency is balanced
        for (int i = 0; i < 26; i++) {
            if (frequency[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
