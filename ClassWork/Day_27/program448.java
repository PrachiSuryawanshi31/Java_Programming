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

        for(Map.Entry<Integer, String> eobj : hobj.entrySet())
        {
            System.out.println("Key :"+eobj.getKey()+" Values :" +eobj.getValue());
        }
        
    }
}