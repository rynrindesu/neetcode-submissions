class Solution {
public List<List<String>> groupAnagrams(String[] strs) {
        
        // Map of Key (representation of an anagram) to the list of anagrams
        Map<String, List<String>> group = new HashMap<>();

        for (String s: strs) {
            char[] wordFreq = new char[26];
            for (int i = 0; i < s.length(); i++) {
                wordFreq[s.charAt(i) - 'a']++;
            }
            
            String key = new String(wordFreq);    // Same wordFreq array produces the same key

            // Check whether the key is present, else create a new ArrayList to store
            group.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(group.values());
    }
}
