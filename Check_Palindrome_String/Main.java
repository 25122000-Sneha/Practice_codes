package Check_Palindrome_String;

public class Main {
    public static void main(String[] args) {
        String str = "malayalam";

        int i=0, j = str.length()-1;

        while(i < j){
            if(str.charAt(i) != str.charAt(j)){
                System.out.println(false);
                break;
            }
            i++;
            j--;
        }
        System.out.println(true);
    }
}
