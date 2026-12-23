import java.util.*;

public class Palindrome
{
    public static void main(String args[])
    {
        Scanner A=new Scanner(System.in);

        System.out.println("Enter String: ");
        String s=A.nextLine();

        Palindrome P= new Palindrome();

        if(P.isPalindrome(s))
        {
            System.out.println("The String is Palindrome.");
        }
        else
        {
            System.out.println("The String is not Palindrome");
        }
        A.close();
    }
    boolean isPalindrome(String s)
    {
        int left=0;
        int right=(s.length()-1);
        
        while(left<right)
        {   
            if(!Character.isLetterOrDigit(s.charAt(left)))
            {
                left++;
            }
            if(!Character.isLetterOrDigit(s.charAt(right)))
            {
                right--;
            }
            if(s.charAt(left)!=s.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
    return true;
    }
}