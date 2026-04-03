package com.example.restassured;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.example.restassured.endpoints.Endpoints;
import java.util.Stack;

public class AppTest 
{
    @Test
    public void shouldAnswerWithTrue()
    {
        Assert.assertTrue( true );
        Endpoints endPts = Endpoints.GET_BOOKINGS;
        String endUrl = endPts.getEndUrl();
        System.out.println("End Url: "+ endUrl);
    }
    @Test 
    public void removeAdjecnetDuplicates(){
        String str = "abbaca";
        Stack<Character> stack = new Stack<Character>();
        for(char c: str.toCharArray()){
            if(!stack.isEmpty() && stack.peek()==c)
                    stack.pop();
            else stack.push(c);    
        }
        System.out.println(stack);
    }
}
