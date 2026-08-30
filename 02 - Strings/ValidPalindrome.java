public class ValidPalindrome {
    public static void main(String[] args) {

        String str = "A man, a plan, a canal: Panama";

        boolean palindrome = true;

        int left = 0;
        int right = str.length() - 1;

        while(left < right) {

            if(!Character.isLetterOrDigit(str.charAt(left))) {
                left++;
            }
            else if(!Character.isLetterOrDigit(str.charAt(right))) {
                right--;
            }
            else {
                if(Character.toLowerCase(str.charAt(left)) !=
                   Character.toLowerCase(str.charAt(right))) {

                    palindrome = false;
                    break;
                }

                left++;
                right--;
            }
        }

        if(palindrome) {
            System.out.println("it is valid palindrome..");
        }
    }
}
