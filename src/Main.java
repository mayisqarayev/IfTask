import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Wide-casting-impilicit-Up casting
//        byte short int long
        //Narrow casting - explicit - Down casting

        //Arithmetic-Riyazi operatorlar(+, -, *, /, %, ++, --)
        //Relational-Muqayise operatorlari(>, >=, ==, !=)
        //Logical-Mentiq operatorlari(&&-ve-and, ||-ve ya-or, !-yox-not)
        //Assignment-Menimsetme operatorlari(=, +=, -=, *=, /=, %=)
        //Ternary
        /*int i = 5;
        System.out.println(i);
        i++;
        System.out.println(i);
        i--;
        System.out.println(i);*/
        /*System.out.println(3 + 2);
        System.out.println(4 - 2);
        System.out.println(2 * 2);
        System.out.println(5.0 / 2);//int/int
        System.out.println(5 % 2);*/

        /*System.out.println(5 > 4);
        System.out.println('A' > 'B');
        System.out.println(5 > 5);
        System.out.println(5 >= 5);
        System.out.println(12 == 13);
        System.out.println(12 != 13);*/

        /*System.out.println(true && false);
        System.out.println(false || false);
        System.out.println(!true);*/

        /*byte i = 9;
//        i += 1;
        i = (byte) (i + 1);*/

        //Ternary-conditional-expression
        /*String result = 5 > 3 ? "Dogrudur" : "Yalnis";
        System.out.println(result);*/

        /*int i = 9;
        if(i>0) {
            System.out.println("i = " + i + " musbetdir");
        } else if (i==0){
            System.out.println("i = " + i + " sifirdir");
        } else {
            System.out.println("i = " + i + " menfidir");
        }*/

        /*if() {

        }else if() {

        }

        int i = 9;
        if(i > 0) {
            if() {

            }
        }*/

        //Switch - Selection operator(Secme operatoru)
        //Switch de olmur -> float, double, long, boolean
        //Break operatoru -> Cari dovreni(Kod blockunu) baglamaq dayandirmaq cixmaq ucun istifade olunan operator.
        //JDK 14 den var. JDK 7 den String destekleyir
        int hefteGun = 3;
         String result = switch (hefteGun) {
            case 1 -> {
                System.out.println("Bazar ertesi");
                yield "Bazar ertesi";
            }
            case 2 -> {
                System.out.println("Cersenbe axsami");
                yield "Cersenbe axsami";
            }
            case 3 -> {
                System.out.println("Cersenbe");
                yield "Cersenbe";
            }
            case 4 -> "Cume axsami";
            case 5 -> "Cume";
            default -> "Hefte ici gun deyil";
        };

        System.out.println("Elde olunan gun -> " + result);

        Object o = 11;
        String netice = switch (o) {
            case null -> "Null deyer";
            case Integer i when i > 10 -> "Integer tipli informasiya -> " + i;
            case Double d -> "Double tipli informasiya -> " + d;
            case String s -> "String tipli informasiya -> " + s;
            default -> "Unexpected";
        };

        int a = new Scanner(System.in).nextInt();
        if(a % 2 == 0 && a != 0) {
            System.out.println(a + " ededi cutdur");
        } else if(a == 0) {
            System.out.println(a + " sifirdir");
        } else {
            System.out.println(a + " ededi tekdir");
        }

    }
}


