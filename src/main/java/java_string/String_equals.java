package java_string;

import java.util.Iterator;

import javax.swing.text.AttributeSet.CharacterAttribute;

public class String_equals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1 = "Hello";
		String str2 = "Hello";
		boolean result = (str1==str2);  //compare reference memory address
		System.out.println("str1==str2 : " + result);
		
		String str3 = new String("Hello");
		String str4 = new String("Hellob");
		
		boolean result1 = (str3==str4);  
		System.out.println("str3==str4 : " + result);

		boolean result2 = str1.equals(str2);
		System.out.println("str1.equals(str2) : " + result2);
		
		
		boolean result3 = str1.equals(str4);
		System.out.println("str1.equals(str4) : " + result3);
		
		StringBuffer sb = new StringBuffer();
		sb.append("test");
		System.out.println(sb.reverse());
		}

}
