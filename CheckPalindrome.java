import java.util.*;
public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();


        // There is a condition here in which  A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward
        if(isPalindrome(str)){
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
        
    }
    public static boolean isPalindrome(String s) {
         int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append((ch));
            }
        }
        String temp = sb.toString().toLowerCase();

        return isThisPossible(temp);
    }
       public static boolean isThisPossible(String s){
        int n = s.length();
        for(int i = 0; i < n/2; i++){
            char ch = s.charAt(i);
            char ch2 = s.charAt(n-i-1);
            if(ch != ch2){
                return false;
            }
        }
        return true;
    }
}
