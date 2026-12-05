class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!stack.isEmpty()) {
                char top = stack.peek();
                if (Math.abs(top - c) == 1 ||
                    (top == 'a' && c == 'z') ||
                    (top == 'z' && c == 'a')) {

                    stack.pop();
                    continue;
                }
            }
            stack.push(c);
        }
        StringBuilder ans = new StringBuilder();
        while (!stack.isEmpty()) {
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
    }
}