class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }
        Stack<Character> stack = new Stack<Character>();
        for (int i = 0; i < s.length(); i++) {
            Character currentChar = s.charAt(i);

            if (currentChar == '{' || currentChar == '(' || currentChar == '[') {
                stack.push(currentChar);
            } else {
                if (stack.isEmpty())
                    return false;
                Character popedStr = stack.pop();

                if (currentChar == ')' && popedStr != '(') {
                    return false;
                }

                if (currentChar == ']' && popedStr != '[') {
                    return false;
                }

                if (currentChar == '}' && popedStr != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
