package OOPS;

import java.security.interfaces.RSAMultiPrimePrivateCrtKey;

public class Car {
    private String color;
    private String brand;
    private String model;
   private int year;
    private int speed;
    // above all are properties
    // method are behaviours to represent properties
    public  void  accelerator(int increment ){
        speed += increment;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }


    // model and year removed so that kal koi akkar
    // issi object ka model and year hi change na karde
    // we just did data hiding

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getSpeed() {
        return speed;
    }

    public  void brake(int decrement){
        speed -= decrement;
        if(speed<0){
            speed =0;
        }
    }
}
