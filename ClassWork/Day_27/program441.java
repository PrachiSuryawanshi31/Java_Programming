import java.util.*;

class program440
{
    public static void main(String A[])
    {
        //Non Synchronized
        HashMap <Integer, String> hobj = new HashMap <Integer, String>();

        hobj.put(11, "Amit");
        hobj.put(12, "Pooja");
        hobj.put(14, "Rohit");
        hobj.put(13, "Sagar");
        hobj.put(14, "Rohit");          //Duplicate key

        System.out.println(hobj);
        
    }
}