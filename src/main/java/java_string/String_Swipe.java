package java_string;

import java.util.Iterator;

public class String_Swipe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Hello";
		char[] ch = s.toCharArray();
		for (int i = ch.length-1; i >= 0; i--) 
		{
			char c = ch[i];
			System.out.println(c);
			
		}
		
		//Swap
		
		int left = 0;
		int right = ch.length-1;
		
		while (left < right) 
		{
			char temp = ch[left];
			ch[left] = ch[right];
			ch[right] = ch[temp];
			left++;
			right--;
			
			
		}
		
	}

}
