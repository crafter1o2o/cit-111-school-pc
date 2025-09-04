package stringManipulation;

public class allAboutStrings {
    public static void main(String[] args) {

        /* god, I love IntelliJ, it's so nice, It also is just so good at making predictions */

        /*
        creating string using a string literal
        similar to primitive variable creation
         */
        String str = "Hello";

        /*
        second way to create a string is through object creation
         */
        String s2 = new String("World");


        /*
        use the method length - in the string class to find the length of the string
         */

        int len, l; //variable that collects the length of the string
        len = str.length();
        System.out.println("The Length of the string 'str' is: "+ len);
        l = s2.length();
        System.out.println("The Length of the string 's2' is: "+ l);



        /*
        we will use charAt on both strings


        defining character variable to store the value
        brought by the method charAt();

         */

        char c = str.charAt(1);
        char ch = s2.charAt(2);
        System.out.println("The Character 'c' is: "+ c);
        System.out.println("The Character 'ch' is: "+ ch);

        // we are checking whether both the string STR and s2 are equal or not
        boolean isEqual ;
        isEqual = str.equals(s2);
        System.out.println("The Words " + str + " and " + s2 + " are equal: " + isEqual);
    }
}
