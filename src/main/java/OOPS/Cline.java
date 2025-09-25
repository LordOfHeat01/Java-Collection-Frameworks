package OOPS;

import java.util.Arrays;
import java.util.Collections;

public class Cline {
    public static int avg(int [] arr){
        return (Arrays.stream(arr).sum() ) / arr.length;
    }
    public static int high (int [] arr){
        return Arrays.stream(arr).min().getAsInt();
    }
    public static void main(String[] args) {
        int in=0;
        int row = Integer.parseInt(args[in++]);// taking total no of rows
        int [][] jagged = new int[row][];
        for(int i = 0;i<row;i++){
            int size = Integer.parseInt(args[in++]);// taking total no. of columns for each row
            jagged[i] = new int [size]; // for each row initialising a new array of length size which is columns only
            for(int j = 0;j < size;j++){
                jagged[i][j] = Integer.parseInt(args[in++]);// filling jagged with elements
            }
        }
        System.out.println( "Your Jagged Array:");
        for(int i =0;i<jagged.length;i++){
            for(int val =0;val<jagged[i].length;val ++ ){
                System.out.print(jagged[i][val]+" ");
            }
            System.out.println("Average of Student " + (i+1) + ": " + avg(jagged[i]));
            System.out.println("Highest marks of Student " + (i+1)+": " + high(jagged[i]) );

        }
    }
}
