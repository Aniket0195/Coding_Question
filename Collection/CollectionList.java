package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

public class CollectionList {
    public static void main(String[] args) {
        
        Collection<String> list = new ArrayList<>();
        list.add("Ram");
        list.add("Shyam");
        list.add("Java");
        list.add("Sql");
        list.add("Html");
        list.add("prime");
        list.remove("Ram");

        Iterator<String> itr = list.iterator();
        while(itr.hasNext())
        {
            
            String newList = itr.next();
             if(newList.equals("Html"))
            {
                itr.remove();
            }
            
           
        }
        System.out.println(list);

        
        List<String> list1 = new LinkedList<>();
        list1.add("Monday");
        list1.add("Tuesday");
        list1.add("Wednesday");
        list1.add("Thrusday");
        
        ListIterator<String>liItr = list1.listIterator();

        while(liItr.hasNext())
        {
           liItr.next();
        }
        while(liItr.hasPrevious())
        {
          System.out.println( liItr.previous()); 
        }

        Vector<String> emp = new  Vector<>();
        emp.add(null);
        emp.add("Guys");
        emp.add("fliv");

        Enumeration<String> e = emp.elements();

        while(e.hasMoreElements())
        {
            System.out.println(e.nextElement());
        } 
        
    }
}
