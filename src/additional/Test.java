package additional;

import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> cache = new LinkedHashMap<>(){
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "Alice");
        cache.put(2, "Bob");
        cache.put(3, "Alice");
        cache.put(4, "Bob");


        for (Map.Entry<Integer, String> entry : cache.entrySet()) {
            System.out.println(entry.getKey() + "->" + entry.getValue());
        }
    }
}
