class Solution {
    public String makeGood(String s) {
        Stack<Character> res= new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(!res.empty()&&Math.abs(s.charAt(i)-res.peek())==32)
            {
                res.pop();
            }
            else res.push(s.charAt(i));
        }
        String ans="";
        while(!res.empty()){
            ans=res.pop()+ans;
        }
        return ans;
    }
}
