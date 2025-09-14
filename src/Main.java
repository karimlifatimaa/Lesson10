import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Map<Integer, String> hm = new HashMap<>();
        hm.put(1,"Asif");
        hm.put(2,"Nigar");
        hm.put(3,"Asif");
        hm.put(6,"Nezrin");
        hm.put(9,"Namiq");
        hm.compute(2,(key,value)->value.toUpperCase());
//        for(String data : hm.values()) {
//            System.out.println(data);
//        }
//        System.out.println(hm.get(9));
//        for(Map.Entry<Integer,String> data: hm.entrySet()) {
//            System.out.println(data.getKey() + " => " + data.getValue());
//        }

//        String evvelkiValue = hm.putIfAbsent(9, "Fatima");
//        System.out.println(evvelkiValue);
//        hm.compute(4,(key,va)->va.toLowerCase());
//
//        for(Map.Entry<Integer,String> data : hm.entrySet()) {
//            System.out.println(data.getKey() + "->" + data.getValue());
//        }




        Map<String,Integer> map = new LinkedHashMap<>();
        map.put("Alma" ,8);
        map.put("Armud",7);
        map.put("Portagal",5);


        System.out.println(map.getOrDefault("Basqa", 0));


//        try {
//            map.compute("gilas",(k,v)->v*2);
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//        System.out.println(map.get("Alma"));
//
//        map.forEach((k,v)-> System.out.println(k+" "+v));

//        for(Map.Entry<String,Integer> entry:map.entrySet()){
//            System.out.println(entry.getKey() + " " + entry.getValue());
//        }









//        System.out.println(map.getOrDefault("Ala", 0));
//        map.remove("Alma",9);
//        //System.out.println(map.get("Ala"));
//        boolean alma = map.containsKey("Alma");
//
//        for(String key : map.keySet()){
//            System.out.println(key+" "+map.get(key));
//        }

    }
}
