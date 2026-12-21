
import java.util.*;

class Solution {

    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        visited = new HashSet<>();

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        int n = s1.length();
        int m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);
        if (i < n && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < n && k < i + 3; k++) {

                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < m && Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < m && k < j + 3; k++) {

                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
