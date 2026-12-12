
class Solution {
    public boolean matchReplacement(
        String s,
        String sub,
        char[][] mappings
    ) {
        boolean[][] canReplace = new boolean[128][128];

        // A character can match itself
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }

        // Store direct replacement mappings
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }

        // Try every possible starting position
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean matched = true;

            for (int j = 0; j < sub.length(); j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (!canReplace[original][target]) {
                    matched = false;
                    break;
                }
            }

            if (matched) {
                return true;
            }
        }

        return false;
    }
}
