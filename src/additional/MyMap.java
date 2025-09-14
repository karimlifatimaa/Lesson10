package additional;

import java.util.LinkedHashMap;
import java.util.Map;

public class MyMap {
    public static void main(String[] args) {
        Map<Person, Integer> ageMap = new LinkedHashMap<>();

        ageMap.put( new Person("Alice", 25),1);
        ageMap.put( new Person("Bob", 30),2);

        for(Map.Entry<Person,Integer> map: ageMap.entrySet()){
            System.out.println(map.getKey().name + " -> " + map.getValue());
        }

//        ageMap.computeIfPresent("Alice", (key, value) -> {
//            value.increaseAge(10);
//            return value;
//        });
//
//
//        try {
//            ageMap.compute("Charlie", (key, person) -> {
//                person.increaseAge(10); // will throw NPE since person is null
//                return person;
//            });
//        } catch (Exception e) {
//            System.out.println("Charlie not found – exception: " + e);
//        }

        // Print map

    }
}
