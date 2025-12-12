package DS;

public class NonRepetaingCharacters {
    public static void main(String[] args) {
        String s="wiiisiiissssswab";
        while(s.length()>0){
            char ch=s.charAt(0);
            int before=s.length();
            s=s.replace(ch+"","");
            int after=s.length();
            if(before==after+1){
                System.out.println(ch);
                break;
            }
        }
    }
}