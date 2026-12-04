class Solution {
    public String longestDupSubstring(String s) {
        int left = 1, right = s.length() - 1;
        String result = "";

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int index = search(s, mid);

            if (index != -1) {
                result = s.substring(index, index + mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private int search(String s, int len) {
        long base = 131;
        long hash = 0, power = 1;

        Map<Long, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < len; i++) {
            hash = hash * base + s.charAt(i);
            power *= base;
        }

        map.computeIfAbsent(hash, k -> new ArrayList<>()).add(0);

        for (int i = len; i < s.length(); i++) {
            hash = hash * base + s.charAt(i)
                   - power * s.charAt(i - len);

            int start = i - len + 1;

            List<Integer> positions =
                map.computeIfAbsent(hash, k -> new ArrayList<>());

            for (int prev : positions) {
                if (s.regionMatches(prev, s, start, len)) {
                    return start;
                }
            }

            positions.add(start);
        }

        return -1;
    }
}