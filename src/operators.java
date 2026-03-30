public class operators {

    public static void main(String[] args) {

        //operaciones

        //aritméticas

        var a = 5;
        var b = 3;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        //operadores de asignación

        a = b;
        System.out.println(a);

        a = b * 2;
        System.out.println(a);

        a += 1; // a = a + 1
        System.out.println(a);

        a -= 1;
        System.out.println(a);
        a *= 2;
        System.out.println(a);
        a /= 2;
        System.out.println(a);
        a %= 1;
        System.out.println(a);

        //Comparación (Relacionales)


        System.out.println(a == b);
        System.out.println(a == 6);
        System.out.println(a == 0);

        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a >= b);
        System.out.println(a < b);
        System.out.println(a <= b);

        //lógicos

        /* Y (AND) Expresiión completa es verdadera
        si todas las partes que se revisan son verdaderas
         */

        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        System.out.println(3 > 2 && 5 == 2);

        /* O (Or) Son falsas si todas son falsas
        pero si hay alguna verdadera dará verdadero

         */
        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);

        System.out.println(3 > 2 || 5 == 2);

        /* No (NOT) es el operador que le da la vuelta
        al resultado; si algo en el momento que se revisa
        es verdadero y lo negamos dará falso o viceversa
         */

        System.out.println(!true);
        System.out.println(!false);

        System.out.println(!(3 > 2) && 5 == 2);

        //Unarios  son los que operan sobre un solo operando

        System.out.println(+b);
        System.out.println(-b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println(b);
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(b);


    }
}
