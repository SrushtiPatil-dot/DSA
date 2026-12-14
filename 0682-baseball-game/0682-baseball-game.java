class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(String s:operations){
            if(s.equals("C")){
                stack.pop();
            }
            else if(s.equals("+")){
                int first = stack.pop();
                int sec = stack.peek();
                stack.push(first);
                int res = first + sec;
                stack.push(res);
            }
            else if(s.equals("D")){
                stack.push(stack.peek() *2);
            }
            else{
                stack.push(Integer.parseInt(s));
            }
        }
        int sum = 0;
        while(!stack.isEmpty()){
            sum +=stack.pop();
        }

        return sum;
    }
}