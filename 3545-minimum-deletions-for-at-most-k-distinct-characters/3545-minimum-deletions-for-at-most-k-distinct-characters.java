class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);
        int distinct = 0;

        for (int x : freq) {
            if (x > 0)    distinct++;
        }
        int ans = 0;

        for (int i = 0; i < 26 && distinct > k; i++) {
            if (freq[i] > 0) {
                ans += freq[i];
                distinct--;
            }
        }
        return ans;
    }
}