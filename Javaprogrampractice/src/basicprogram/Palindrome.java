package basicprogram;



public class Palindrome {

	public static void main(String[] args) {
		String a="aacaav";
		String reverse="";
		for(int b=a.length()-1;b>=0;b--)
		{
			reverse=reverse+a.charAt(b);
			
			
		}
		
		if(reverse.equals(a))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not a palindrome");
		}

	}

}
