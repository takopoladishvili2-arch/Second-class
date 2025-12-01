public class Main {
    public static void main () {
        byte a ='5';
        float b =0.34f;
        int d = 10;
        int f = 234;
        long p = 6789999;

        boolean c = (a>=b && d<f );
        boolean l = !((a>=b) ||  (d>f));
        boolean k = (d != a);



        System.out.println (c);
        System.out.println((a+p) > (f%a));
        System.out.println( k );

        String nameFull = "თამარ";
        String surnameFull = "ფოლადიშვილი";
        String verificationStatu = "Verified";
        String userName = "CDNtako";
        String allow = "verified";
        String notAllow = "Rrejected";


        System.out.println( "მომხმარებელი " + userName + " " +"\nვერიფიკაციის სტატუსია " + verificationStatu );

        if (allow == verificationStatu){
        System.out.println("წარმატებულ ფრენას გისურვებთ");};

        if (allow != verificationStatu);
        System.out.println("სამწუხაროდ, ვერ გაიარეთ ვერიფიკაცია");





    }
}