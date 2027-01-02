
class Solution {
    public int secondHighest(String s) {

        boolean[] digits = new boolean[10];

        // Step 1: Store all unique digits
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digits[ch - '0'] = true;
            }
        }

        // Step 2: Find second largest digit
        int count = 0;

        for (int i = 9; i >= 0; i--) {

            if (digits[i]) {
                count++;

                if (count == 2) {
                    return i;
                }
            }
        }

        return -1;
    }
}
