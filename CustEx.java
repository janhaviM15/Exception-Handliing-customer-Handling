package exceptionHandling;

class CustomException extends Exception
{
	public CustomException(String str)
	{
		super(str);
	}
}
public class CustEx 
{
	static void message(String s)throws CustomException
	{
		if(s==null)
		{
			throw new CustomException("Please import some MESSAGE!!!");
		}
		else
		{
			System.out.println("Message is:"+s);
		}
		
	}

	public static void main(String[] args) 
	{
		try
		{
			message("janhvi " );
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Rest line of code!!!");
	}

}
