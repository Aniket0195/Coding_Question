package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionList {
    public static void main(String[] args) {
        
        Collection<String> list = new ArrayList<>();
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
        
    }
}
