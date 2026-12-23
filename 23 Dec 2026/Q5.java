class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> one= new Stack<>();
        Stack<Character> two = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='#')
            {
                if(!one.empty())one.pop();
            }
            else one.push(s.charAt(i));
        }
        for(int i=0;i<t.length();i++)
        {
            if(t.charAt(i)=='#')
            {
                if(!two.empty())two.pop();
            }
            else two.push(t.charAt(i));
        }
       return one.equals(two);
        
    }
}
