public class Hashcollision {
    public static void main(String[] args) {
        System.out.println(collision("ABC"));// HERE THE HASH CODE FOR THE BOTH THE STRING IS SAME THIS IS KNOWN AS COLLISION
        System.out.println(collision("CBA"));//finite no of output hi atteh hai but input toh kuch bhi ho sakta hai
    }
    public  static int collision(String key){
        int sum=0;
        for(char c : key.toCharArray()){
            sum +=(int) c;
        }
        return sum %10;
    }
}
