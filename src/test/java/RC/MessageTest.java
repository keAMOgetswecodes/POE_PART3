/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package RC;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class MessageTest {
    
    @Test
    public void testSentMessagesArray() {
        Message mes = new Message();
        mes.populateTestData();
        
        List<String> sentMessages = mes.getSentMessages();
        assertTrue("Should contain 'Did you get the cake?'", 
                   sentMessages.contains("Did you get the cake?"));
        assertTrue("Should contain 'It is dinner time!'", 
                   sentMessages.contains("It is dinner time!"));
        assertTrue("Should contain longest message", 
                   sentMessages.contains("Where are you? You are late! I have asked you to be on time."));
    }
    
    @Test
    public void testLongestMessage() {
        Message mes = new Message();
        mes.populateTestData();
        
        String longest = mes.findLongestSentMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }
    
    @Test
    public void testSearchByRecipient() {
        Message mes = new Message();
        mes.populateTestData();
        
        List<String> messages = mes.searchMessagesByRecipient("+27838884567");
        assertEquals(2, messages.size());
        assertTrue(messages.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(messages.contains("Ok, I am leaving without you."));
    }
}
