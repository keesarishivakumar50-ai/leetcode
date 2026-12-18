class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for(int x : asteroids){
            boolean alive = true;
            while(alive && !stack.isEmpty() && x < 0 && stack.peek() > 0){
                if(stack.peek() < -x) stack.pop();
                else{
                    if(stack.peek() == -x) stack.pop();
                    alive = false;
                }
            }
            if(alive) stack.push(x);
        }
        int[] ans = new int[stack.size()];
        for(int i = ans.length - 1 ; i >= 0 ; i--){
            ans[i] = stack.pop();
        }
        return ans;
    }
}