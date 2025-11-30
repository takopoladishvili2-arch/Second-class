import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class Main2 {
    public static void main(){
        String birthDate = "02.01.1997";
        String birthPlace = "თბილისი";
        String birthCountry = "Sakartvelo";
        String birthCountryGe = "საქართველო";

//
//        System.out.println(birthDate.charAt(6));
//        System.out.println(birthDate.indexOf("9"));
//        System.out.println(birthDate.getBytes(StandardCharsets.UTF_8));
//        System.out.println(birthDate.getBytes(StandardCharsets.UTF_32BE));
//        System.out.println(birthDate.toLowerCase(Locale.ROOT));
//        System.out.println(birthCountryGe.toLowerCase());
//        System.out.println("სიმბოლოების რაოდენობა \"birth\" დაბადების თარიღში " + birthDate.length());
//        System.out.println("დაბადების ადგილია- " + birthPlace);
//        System.out.println("How many symbols are in  "+birthCountry.length());

        //System.out.println("" +birthPlace == birthCountry);
//        System.out.println("         "+birthPlace.equals(birthCountryGe));
//
//
//        System.out.println(birthPlace+ " " + birthCountryGe );
        //System.out.println(birthPlace.concat(birthCountryGe));
        System.out.println(birthPlace.length());
        System.out.println(birthCountry.indexOf("k"));
        System.out.println(birthCountryGe.charAt(3));
        System.out.println(birthCountry.contains("lo"));
        System.out.println(birthCountry.replace("S" , "A"));


        System.out.println(birthCountry.equals(birthCountryGe));




//
//        System.out.println(birthDate !=birthCountry);
//        System.out.println(birthPlace.replaceAll("თბილისი", "Tbilisi"));


        String one = "100";
        int two = 10;
        byte tree = 2;

        System.out.println(one+two+tree);
        System.out.println(two + tree);
        System.out.println(two / tree);
        System.out.println(two % tree);
        System.out.println(tree *  two);
        System.out.println(one + two);



        int x =100000;
        int y = 222;
        byte b = 127;
        byte by = -128;
        short s = 32456;
        double d = 0.9876;
        float f = 2.5f;


//        System.out.println(Math.max(x,y));
//        System.out.println(Math.min(x,y));
//        System.out.println(Math.abs(by));












    }



}