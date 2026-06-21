
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */
public class Accounttest 
{
    @Test
    void check1()
    { 
        BankAccount b=new BankAccount(1000);
       b.deposit(500);
       Assertions.assertEquals(1500.0,b.checkbalance() );
  
    }
    @Test
    void check2()
    {
         BankAccount b=new BankAccount(1000);
         boolean result=b.withdraw(500);
         assertTrue(true);
         Assertions.assertEquals(500,b.checkbalance());
    }
    @Test
    void check3()
    {
        BankAccount b=new BankAccount(1000);
        Assertions.assertEquals(500, b.checkbalance());
    }
    
}
