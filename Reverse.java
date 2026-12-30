/* Revert the order of words of a string in place

so given:

The quick brown fox jumps over the lazy dog

The result is:

dog lazy the over jumps fox brown quick The

- Clarifying questions:
. What are our size constraints?
. What happens with double spaces? (kept)
	"Amburgers   and  wootbeer" => wootbeer  and   Amburgers
. What happens with other kinds of whitespace? (kept too)
. What happens with capitalization? Will it be kept? (kept)
. Discuss input and output! Types and constraints
. Discuss immutability. Strings are immutable. To do this in place you need a char array.
. Mmmmmmaybe discuss enocding, though in practice this should be transparent to us
. Discuss edge cases and caveats
	º What if the string starts with leading or trailing whitespace?
		" Amburgers and wootbeer" => "wootbeer and Amburgers "

Steps:

- Reverse all the string character-wise by swapping the first character
- Then reverse the characters in each word

*/

class Reverse {
	public static void main(String[] args){
		System.out.println(reverse("The quick brown fox jumps over the lazy dog"));
		System.out.println(reverse("Amburgers and wootbeer"));
	}

	public static String reverse(String str){
		return revertWords(revertChars(str));
	}

	public static String revertChars(String str){
		char[] data = str.toCharArray();
		int n = data.length;
		for(int i = 0; i < n/2; i++){
			char temp = data[i];
			data[i] = data[n-1-i];
			data[n-1-i] = temp;
		}
		return new String(data);
	}

	public static String revertWords(String str){
		int n = str.length();
		StringBuilder sb = new StringBuilder();

		int startOfCurrentWord = 0;
		int endOfCurrentWord = 0;

		for(int i = 0; i < n; i++){
			if(str.charAt(i) == ' ' && i > 0) {
				endOfCurrentWord = i;

				sb.append(
					revertChars(
						str.substring(startOfCurrentWord, endOfCurrentWord))
				).append(' ');

				startOfCurrentWord = i + 1;
			}
		}
		return sb.toString();
	}

}