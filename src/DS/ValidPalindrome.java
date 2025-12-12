package DS;

public class ValidPalindrome {
    public static void main(String[] args) {
        String s1 = "A man a plan a canal Panama";
        String s=s1.toLowerCase();
        boolean flag=false;
        int i=0, j=s.length()-1;
        while(i<j){
            if (s.charAt(i)==s.charAt(j)){
                i++;
                j--;
            }else{
                flag=true;
                System.out.println("Not a valid Palindrome String");
                break;
            }
        }
        if(!flag) System.out.println("Palindrome String");
    }
}
