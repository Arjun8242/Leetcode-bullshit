class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st=new Stack<>();

        for(char ch:s.toCharArray()){
            if(ch=='#'){
                if(!st.isEmpty()) st.pop();
            }
            else st.push(ch);
        }

        String a=st.toString();
        st.clear();

        for(char ch:t.toCharArray()){
            if(ch=='#'){
                if(!st.isEmpty()) st.pop();
            }
            else st.push(ch);
        }

        return a.equals(st.toString());
    }
}