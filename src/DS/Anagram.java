package DS;

public class Anagram {
    public static void main(String[] args) {
        String s1="india";
        String s2="nidia";

        if(isAnagram(s1, s2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not anagram");
        }
    }

    private static boolean isAnagram(String s1, String s2) {
        while (s1.length()==s2.length()){
            if (s1.length()==0 && s2.length()==0) return true;
            char a=s1.charAt(0);
            s1=s1.replace(a+"", "");
            s2=s2.replace(a+"", "");
        }
        return false;
    }
}
