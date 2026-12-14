class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> stack1 = new ArrayDeque<>();
        Deque<Character> stack2 = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            if(ch == '#'){
                if(!stack1.isEmpty()){
                    stack1.pop();
                } 
            }
            else{
                stack1.push(ch);
            }
        }

        for(char ch: t.toCharArray()){
            if(ch == '#'){
                if(!stack2.isEmpty()){
                    stack2.pop();
                } 
            }
            else{
                stack2.push(ch);
            }
        }

        return stack1.toString().equals(stack2.toString());
    }
}