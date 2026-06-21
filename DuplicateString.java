
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */
public class DuplicateString
{
   
    

    public Map<Character,Integer> dupli(String data)
    {
       
         
       HashMap<Character,Integer> count=new LinkedHashMap<>();
       for(Character ch:data.toCharArray())
       {
           count.put(ch, count.getOrDefault(ch, 0)+1);
     
    }
       count.entrySet().removeIf(entry->entry.getValue()<=1);
        return count;
      
    }
   public  boolean reverse(String old,String new1)
    {
        StringBuilder sr=new StringBuilder(old);
        System.out.println("reverse of string"+sr.reverse().toString());
         sr.equals(new1);
         return true;
       
    }
    public String removespace(String data)
    {
      
        return data.replaceAll("\\s", "");
        
    
      
    }
    
}
