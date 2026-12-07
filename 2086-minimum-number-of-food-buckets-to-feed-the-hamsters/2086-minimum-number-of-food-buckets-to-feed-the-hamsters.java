class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedily place bucket to the right (i + 1) to potentially cover i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i + 1 (bucket) and i + 2 (already fed if it's 'H')
                } 
                // 2. Otherwise, must place bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. No adjacent empty spot available
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}