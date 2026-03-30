public class DataTypes {

    public static void main(String[] args) {

        //Tipos de datos primitivos

        int myInt = 32;
        System.out.println(myInt);

        double myDouble = 1.64;
        System.out.println(myDouble);
        // float, long, byte

        char myChar = 'a';
        System.out.println(myChar);

        boolean myBoolean = true;
        myBoolean = false;
        System.out.println(myBoolean);

        String myString = "Hola Mundo";
        System.out.println(myString);

        //Tipo de dato en tiempo de compilación

        System.out.println(myString.getClass().getSimpleName());

    }
}
