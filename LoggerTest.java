

import com.mycompany.softwaretestting.Logger;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */
public class LoggerTest
{
    
    @Test
    public void testInstance()
    {
       Logger lo=Logger.getInstance();
       
       Logger lo1=Logger.getInstance();
        assertSame(lo1,lo);
    }
}
