// 3983. Subsequence After One Replacement


class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (n > m) return false;
        if (n == 1) return true; // hamesha true (replace kar ke match)

        // left[i] = earliest index in t where s[0..i] match ho jaye
        int[] left = new int[n];
        java.util.Arrays.fill(left, -1);
        
        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) p++;
            if (p == m) break;
            left[i] = p++;
        }
        // already subsequence hai
        if (left[n - 1] != -1) return true;

        // right[i] = latest index in t where s[i..n-1] match ho jaye
        int[] right = new int[n];
        java.util.Arrays.fill(right, -1);
        
        p = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (p >= 0 && t.charAt(p) != s.charAt(i)) p--;
            if (p < 0) break;
            right[i] = p--;
        }

        // har position i par replace try karo
        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? -1 : left[i - 1];
            int R = (i == n - 1) ? m : right[i + 1];

            // prefix possible ho aur suffix possible ho
            if ((i == 0 || left[i - 1] != -1) && 
                (i == n - 1 || right[i + 1] != -1) && 
                L + 1 < R) {
                return true;
            }
        }
        return false;
    }
}
