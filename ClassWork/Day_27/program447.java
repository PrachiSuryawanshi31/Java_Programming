import java.util.*;

class program446
{
    public static void main(String A[])
    {
        //Non Synchronized
        HashMap <Integer, String> hobj = new HashMap <Integer, String>();

        hobj.put(11, "Amit");
        hobj.put(12, "Sagar");
        hobj.put(13, "Rohit");
        hobj.put(14, "Pooja");           

        System.out.println(hobj);

        Set keys = hobj.keySet();   

        System.out.println(keys);

        System.out.println(hobj.containsKey(12));       //true
        System.out.println(hobj.containsKey("Rohit"));  //false

        
    }
}