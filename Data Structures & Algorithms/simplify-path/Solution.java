class Solution {
    public String simplifyPath(String path) {
        StringBuilder str = new StringBuilder();
        Deque<String> stack = new ArrayDeque<>();
        
       
        for (String part : path.split("/")){
            if (part.isEmpty() || part.equals(".")) continue;
            else if(part.equals("..")){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }else{
                stack.push(part);
            }
           

        }
        if (stack.isEmpty()){
            return "/";
        }
        while (!stack.isEmpty()){
            str.append("/").append(stack.removeLast());

        }

        return str.toString();
        
    }
}
