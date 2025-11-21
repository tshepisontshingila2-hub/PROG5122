/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package chat.app;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_Lab
 */
public class loginTest {
    
    
    /**
     * Test of log method, of class login.
     */
    @Test
    public void testLog() {
        System.out.println("log");
        login instance = null;
        instance.log();
        // TODO review the generated test code and remove the default call to fail.
       
    }

    /**
     * Test of checkUserDetails method, of class login.
     */
    @Test
    public void testCheckUserDetails() {
        System.out.println("checkUserDetails");
        String username = "";
        String password = "";
        login instance = null;
        boolean expResult = false;
        boolean result = instance.checkUserDetails(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
     
    }
    
}
