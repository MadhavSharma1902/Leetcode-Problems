class Solution {
    public String resultingString(String s) {
        java.util.Stack<Character> st = new java.util.Stack<>();
        for (char c : s.toCharArray()) {
            if (!st.empty() &&
                (Math.abs(st.peek() - c) == 1 || Math.abs(st.peek() - c) == 25))
                st.pop();
            else
                st.push(c);
        }
        StringBuilder ans = new StringBuilder();
        while (!st.empty()) ans.append(st.pop());
        return ans.reverse().toString();
    }
}