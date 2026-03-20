package testngKeywords;

import org.testng.annotations.Test;

public class InvocationCountDemo1 {

	 @Test(invocationCount=3)
	    public void test()
	    {
	    	System.out.println("This is method for invocation count test and will 3 times");
	    }
	    
}
