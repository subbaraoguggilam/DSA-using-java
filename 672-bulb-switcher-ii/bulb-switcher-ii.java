class Solution {
    public int flipLights(int n, int presses) {
        // Only the first 3 bulbs matter
        n = Math.min(n, 3);

        if (presses == 0) return 1;                    // only the initial state
        if (n == 1) return 2;                          // on, off
        if (n == 2) return presses == 1 ? 3 : 4;
        if (presses == 1) return 4;                    // n >= 3
        return presses == 2 ? 7 : 8;
    }
}