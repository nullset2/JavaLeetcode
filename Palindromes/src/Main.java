public class Main {

    /* given a string, determine if it is possible to make a palindrome by removing at most one character*/

    /* 'aba' => true, already a palindrome, and if you remove 'b' it's a palindrome too
       'abrac' => false, cannot make a palindrome
       'abracadabra' => true, already a palindrome but no other possibilities
       'acdndnca'=> true

     First case:

     aba =>
        ba
        aa
        ab
     */

    public static Boolean isPalindrome(String str){
        for(int i =0; i < str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length() - i - 1)){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String str = "acnnnca";
        StringBuffer sb = new StringBuffer();
        if(!isPalindrome(str)) {
            for(int i =0; i < str.length(); i++){
                for(int j = 0; j < str.length(); j++){
                    if(i != j)
                        sb.append(str.charAt(j));
                }

                if(isPalindrome(sb.toString())){
                    System.out.println(true);
                    return;
                }
            }
            System.out.println(false);
            return;
        }

        System.out.println(true);
        return;
    }
}
