/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import chatapp.Chatapp;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Edvania Rodrigues
 */
public class chatAppUnitTest {
    
    @Test
    public void testCheckUsername_Valid() {
        assertTrue(Chatapp.checkUsername("ab_c"));  
    }

    @Test
    public void testCheckUsername_Invalid() {
        assertFalse(Chatapp.checkUsername("abcdef"));  
    }

    @Test
    public void testCheckPasswordComplexity_Valid() {
        assertTrue(Chatapp.checkPasswordComplexity("Pass@123"));  
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoSpecialChar() {
        assertFalse(Chatapp.checkPasswordComplexity("Password1"));  
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_TooShort() {
        assertFalse(Chatapp.checkPasswordComplexity("P@1a"));  
    }

    @Test
    public void testCheckCellPhoneNumber_Valid() {
        assertTrue(Chatapp.checkCellPhoneNumber("+27831234567"));  
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_NoPlus() {
        assertFalse(Chatapp.checkCellPhoneNumber("27831234567"));  
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_Letters() {
        assertFalse(Chatapp.checkCellPhoneNumber("+2783abc456"));  
    }

    @Test
    public void testLoginUser_ValidCredentials() {
        Chatapp.setStoredUsername("abc_");
        Chatapp.setStoredPassword("Test@123");
        assertTrue(Chatapp.loginUser("abc_", "Test@123"));  
    }

    @Test
    public void testLoginUser_InvalidCredentials() {
        Chatapp.setStoredUsername("abc_");
        Chatapp.setStoredPassword("Test@123");
        assertFalse(Chatapp.loginUser("wrong", "pass"));  
    }
}
