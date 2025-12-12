package DS;
//Input        "pwwkew"
//Explanation: "wke"
public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s="pwwkew";
        String temp="";
        int max=Integer.MIN_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char c=s.charAt(i);
            if (!temp.contains(c+"")){
                temp+=c;
            }
            continue;
        }
        System.out.println(temp);
    }
}