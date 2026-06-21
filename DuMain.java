
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;




public class DuMain 
{
    DuplicateString dd=new DuplicateString();
    
    @Test
    void  check1()
    {
        
        String data="sabira";
     Map<Character,Integer> expected = new LinkedHashMap<>();
    expected.put('a', 2);
        Assertions.assertEquals(expected,dd.dupli(data));
    }
    @Test
    
    void check2()
    {
       
        String old="sabira";
        String new1="aribas";
        Assertions.assertTrue(dd.reverse(old,new1));
        
    
    }
    @Test
    void check3()
    {
        String s="sabi ra";
        String excep="sabira";
        Assertions.assertEquals(excep,dd.removespace(s));
    }

   
}