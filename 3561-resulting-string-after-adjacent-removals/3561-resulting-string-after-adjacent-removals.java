class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int n = sb.length();
            if (n > 0 && adj(sb.charAt(n - 1), c)) {
                sb.deleteCharAt(n - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private boolean adj(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }
}