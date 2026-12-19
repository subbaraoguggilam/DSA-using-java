class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String w : words) {
            if (i + w.length() > s.length() || !s.startsWith(w, i)) {
                return false;
            }
            i += w.length();
            if (i == s.length()) {
                return true;
            }
        }
        return false;
    }
}