import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hashmap {
    public static void main (String[] args) throws java.lang.Exception {
        // your code goes here
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "AKSHIT");
        map.put(2, "Neha");
        map.put(3, "Shubam");
        map.put(null, "Viput");// first we mapped viput to null
        map.put(null, "Ram");// now we mapped ram to null which is not allowed only, for this on one null values is allowed
        System.out.println(map);
        String s = map.get(31);
        System.out.println(s);
        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Neha"));// give boolean result and is case-sensitive both this & above wala takes O(1) time
        /*
        Set<Integer> integers = map.keySet();
        set is like list , which don't contain duplicates
        */
        for (Integer i : map.keySet()) { // use Integer i instead of int i to handle null keys of an map
            System.out.println(map.get(i));
        }
        //there is no order in hashmap o/p may be different in hash map
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        //above is the collection of keys
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
            entry.setValue(entry.getValue().toUpperCase()); // convert all letter to capital value
        }
        System.out.println(map);
        // map.remove(1); to remove entry at key 1
        //map.remove(1,"Nitin");// to remove element from map with the key , but if key is correct and value is different it will not work
        // above is another way to run loop in hashmap
        map.put(4, "Taps");
        System.out.println("CONTAINSKEY METHOD RETURNS BOOLEAN VALUE IF THE KEY IS PRESENT OR NOT " + map.containsKey(4));
        System.out.println("MAP.GET METHOD TAKES THE VALUES OF KEY AND RETURNS THE VALUES PAIRED TO IT " + map.get(4));

    }

}
