package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class CollectionList {
    public static void main(String[] args) {
        
        Collection<String> list = new ArrayList<>();
        List<String> list1 = new LinkedList<>();
        list.add("Ram");
        list.add("Shyam");
        list.add("Java");
        list.add("Sql");
        list.add("Html");
        
        list.remove("Ram");

        Iterator<String> itr = list.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }

        ListIterator<String>liItr = list1.listIterator();

        while(liItr.hasNext())
        {
            System.out.println(liItr.next());
        }
        
    }
}
