package java_string;

public class Count_Vowels_Consonants_Space {

	public static void main(String[] args) {

		String str = "My name is shivam. !#@#**(#*E747783";
		int vowels = 0;
		int consonants = 0;
		int space = 0;
		int special_char = 0;
		int number = 0;
		String str1 = str.toLowerCase();

		for (char c : str1.toCharArray()) {
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
				vowels++;
			
			//else if (c >= 'a' && c <= 'z')
			else if(Character.isLetter(c))
				consonants++;
			//else if (c == ' ')
			else if (Character.isWhitespace(c))
				space++;

			// else if (c == '1' || c == '2' || c == '3' || c == '4' || c == '5' || c == '6' || c == '7' || c == '8'
			// 		|| c == '9' || c == '0')
			else if (Character.isDigit(c))
			number++;

			// else if (c == '~' || c == '!' || c == '@' || c == '#' || c == '$' || c == '%' || c == '^' || c == '&'
			// 		|| c == '*' || c == '(' || c == ')' || c == '_' || c == '+' || c == '{' || c == '}' || c == '|'
			// 		|| c == ':' || c == '"' || c == '<' || c == '>' || c == '?' || c == '[' || c == ']' || c == '\\'
			// 		|| c == ';' || c == '\'' || c == ',' || c == '.' || c == '/' || c == '-' || c == '=')
				else 
				special_char++;

		}
		
		System.out.println("Vowels " + vowels);
		System.out.println("Constants " + consonants);
		System.out.println("Space " + space);
		System.out.println("Special character " + special_char);
		System.out.println("Numbers " + number);

	}
}
