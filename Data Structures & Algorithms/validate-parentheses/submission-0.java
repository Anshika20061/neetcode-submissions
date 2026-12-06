class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> symbol = new HashMap<>();
        symbol.put(')', '(');
        symbol.put('}', '{');
        symbol.put(']', '[');

        for(char c : s.toCharArray()) {
            if(symbol.containsKey(c)) {
                if(!stack.isEmpty() && stack.peek() == symbol.get(c)) {
                    stack.pop();
                }
                else {
                    return false;
                }
            }
            else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
