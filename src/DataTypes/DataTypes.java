package DataTypes;

public class DataTypes {
    public static void main (String args[]){

        byte a = 4;
        System.out.println("Byte data type:" +a);
        System.out.println("Size of Byte:" +Byte.SIZE);
        System.out.println("Range from:" + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);


        short b = 34;
        System.out.println("\nShort data type:" +b);
        System.out.println("Size of Short:" +Short.SIZE);
        System.out.println("Range from" + Short.MIN_VALUE + "to " + Short.MAX_VALUE); 


        int c = 20;
        System.out.println("\nInt data type:" +c);
        System.out.println("Size of Int:" +Integer.SIZE);
        System.out.println("Range from" + Integer.MIN_VALUE + "to " + Integer.MAX_VALUE);


        float d = 30.9f;
        System.out.println("\nFloat data type:" +d);
        System.out.println("Size of Float:" +Float.SIZE);
        System.out.println("Range from" + Float.MIN_VALUE + "to " + Float.MAX_VALUE);


        double e = 2.333;
        System.out.println("\nDouble data type:" +e);
        System.out.println("Size of Double:" +Double.SIZE);
        System.out.println("Range from" + Double.MIN_VALUE + "to " + Double.MAX_VALUE);


        boolean f = true;
        System.out.println("\nBoolean data type: " + f);
        System.out.println("Boolean has no fixed size or numeric range");

        char g = 'a';
        System.out.println("\nChar data type:" +(int)g);
        System.out.println("Size of Character:" +Character.SIZE);
        System.out.println("Range from: " + (int) Character.MIN_VALUE + " to " + (int) Character.MAX_VALUE);
    }
}

    
