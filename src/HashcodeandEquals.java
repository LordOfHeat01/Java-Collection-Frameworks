import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashcodeandEquals {
    public static void main(String[] args) {
        HashMap<Person, String> map = new HashMap<>();
        Person p1 = new Person("Alice",1);
        Person p2 = new Person("Bob",2);
        Person p3 = new Person("Alice",1);
        // object 3 hai per hai 2 hi log
        map.put(p1,"Engineer");// hashcode1 --> index1        hashcode1 --> index1
        map.put(p2,"Designer");// hashcode2 --> index2        hashcode2 --> index2
        map.put(p3,"Manager");// hashcode3 --> index3         hashcode1 --> index3-->equals-->replace
        //p1 and p3 two different objects hai, toh inka hash code alag ayega
        //what we want that p3 jo ki alice hi hai, uski designation manager hojaye,
        System.out.println("HashMap size: " + map.size());//  output will be 3
        // output after change will be:
        System.out.println("Value for p1: " + map.get(p1));// Engineer
        // output after change will be:
        System.out.println("Value for p3: " + map.get(p3));//Manager
        // output after change will be:
        System.out.println(p1);



       Map<String, Integer> map1 = new HashMap<>();
       map1.put("Shubham",90);// hashcode1--> index1
        map1.put("Neha",90);// hashcode2--> index2
        map1.put("Shubham",99);// hashcode1--> index1 --> equals() --> replace
        //

    }

}
class Person{
    private  String name;
     private  int id;

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,id); //
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj){ return true;}//same hi object check kar rahe hai
        // we want every person should have different hash code
        // when equality is checked then check id also name
        if (obj == null){return false;}
        if (getClass() != obj.getClass()){return  false;}
        Person other = (Person) obj;
        return id == other.getId() && Objects.equals(name, other.getName());
        // the above line check weather two persons are equal
        // p3.equals(p1) check hoga ek taraha se , intern call hoga
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name;
    }

    public Person(String name , int id){
         this.name = name ;
         this.id = id;

     }
}
// this is very import that whenever you make custom class make sure that it's hashcode and equals method should be written