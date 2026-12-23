class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char p=s.charAt(i);
            if(!st.empty()&&st.peek()==p)
            {
                st.pop();
            }
            else
            {
                st.push(p);
            }
        }
        String ans="";
        while(!st.empty())
        {
            ans=ans+st.pop();
        }
        String act="";
        for(int i=ans.length()-1;i>=0;i--)
        {
            act=act+ans.charAt(i);
        }
        return act;
        
    }
}
