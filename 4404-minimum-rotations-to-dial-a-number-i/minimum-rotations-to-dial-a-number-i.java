class Solution {
    public int minRotations(String s) {
         int pointer = 0;
        int total = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            int diff = Math.abs(digit - pointer);
            total += Math.min(diff, 10 - diff);
            pointer = digit;
        }

        return total;
    }
}