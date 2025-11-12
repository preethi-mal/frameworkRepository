package panCardMock;

import org.mockito.Mockito;

class PANCard
{
	public  String panValidation(String pancard)
	{
		if(pancard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true)
		{
			return "is valid pan" ;
		}
		else
		{
			return "is invalid pan";
		}
	}
	
	public static PANCard getMockObject()
	{
		PANCard mocObj = Mockito.mock(PANCard.class);
		Mockito.when(mocObj.panValidation("ABCDE1234A")).thenReturn("valid PAN card");
		Mockito.when(mocObj.panValidation("ABCDE1234B")).thenReturn("valid PAN card");
		Mockito.when(mocObj.panValidation("ABCDE1234C")).thenReturn("invalid PAN card");
		
		return mocObj;
	}
	
}
public class MockingTest

{

	public static void main(String[] args)
	{
		PANCard obj = PANCard.getMockObject();
		System.out.println(obj.panValidation("ABCDE1234A"));

	}

}
