class Solution {
    public int evalRPN(String[] tokens) {
        int result = 0;
        String operators = "+-*/";
        Stack<Integer> stack = new Stack<>();
        for(String token : tokens){
            if(!operators.contains(token)){
                stack.push(Integer.parseInt(token));
            }else{
                int a = Integer.valueOf(stack.pop());
                int b = Integer.valueOf(stack.pop());
                switch(token){
                    case "+":
                    stack.push(b+a);
                    break;
                    case "-":
                    stack.push(b-a);
                    break;
                    case "*":
                    stack.push(b*a);
                    break;
                    case "/":
                    stack.push(b/a);
                    break;
                }
            }
        }
        result = Integer.valueOf(stack.pop());
        return result;
    }
}