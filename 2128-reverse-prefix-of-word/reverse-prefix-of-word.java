class Solution {
    public String reversePrefix(String word, char ch) {

        StringBuilder sb = new StringBuilder(word);

        int index=word.indexOf(ch);

        if(index==-1) return word;

        int slow=0;
        int fast=index;

        while(slow<fast){
            char temp=sb.charAt(slow);
            sb.setCharAt(slow, sb.charAt(fast));
            sb.setCharAt(fast,temp);
            slow++;
            fast--;

        }

        return sb.toString();
        
    }
}