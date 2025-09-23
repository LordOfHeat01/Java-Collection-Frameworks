package OOPS;

public class Test {
    public static void main(String[] args) {
//        Car car = new Car();
//
//        Cat cat = new Cat();
//        Animal dog = new Dog();
//        // object is of dog and reference is of Animal
//        // Animal is a superclass and Dog is a child class
//        //we can assign object of subclass to refernce of super class
//        // this was polymorphism klk
//        dog.makesound();
////        Dog d= new Dog();
////        d.makesound();  this will call makesound of dog

//        System.out.println(sum(1,2,73));
//        System.out.println(sum(5,6));
//        int x = 140;
//        System.out.println(mulby10(x));
//        System.out.println(x);
        Cat a = new Cat();//a is reference to memory location
        a.name= "bob";
        Cat cat=makecatnametouppercase(a);
        System.out.println(cat.name);
        System.out.println(a.name);
        // in conclusion same memory location is being transferred
        // across all the cat and a in main and makename function
        // in which bob is converted to uppercase as BOB
        System.out.println(fun('a','b','z'));
    }
    public static Cat makecatnametouppercase(Cat cat){// here this cat is pointing to same memory location
        cat.name=cat.name.toUpperCase();
        return cat;//address hi toh return kiya hai

    }
    private static int mulby10(int x){return x * 10;}
    private  static int sum (int a,int b){
        return a+b;
        // this is called function overloading
    }
    //int sum (int a,int b) this is method signature naam + parameters list
    protected static char sum (int a,int b,int c){
        int  ch = c+ a+b;
        return (char) ch;
    }
    public static char fun(char ...x){
        int total =0;
        for(char ch :x){
            total +=ch;
        }
        return (char) total;

    }
}
