class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length() ) return false;

        Map<Character, Integer> hash1 = new HashMap<Character, Integer>();
        Map<Character, Integer> hash2 = new HashMap<Character, Integer>();

        for (int i = 0; i < s.length(); i++) {
            hash1.put(s.charAt(i), hash1.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            hash2.put(t.charAt(i), hash2.getOrDefault(t.charAt(i), 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (!hash1.get(s.charAt(i)).equals(hash2.get(s.charAt(i)))) return false;
        }


        return true;

    }
}
