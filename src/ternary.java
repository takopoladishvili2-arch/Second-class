void main() {
    int minAge=20;
    int currenctAge =45;

    String allow = (currenctAge>minAge) ? "გავცემთ სესხს" : "არ გავცემთ სესხს";
    System.out.println(allow);


    int number = 7;

    String FX = (number % 2 ==0) ? "ლუწია" : "კენტია" ;
    System.out.println(FX);


    int customerAge= 20;

    String GG = (customerAge>=18 )? "ზრდასრულია" : "არასწრულწლოვანია";
    System.out.println(GG);

    int number1 = -34;

    String Nj = (number1 > 0) ? "დადებითია" :
            (number1 < 0) ? "უარყოფითია" :
                    "ნულია";

    System.out.println(Nj);


    int userAge = 20;
    boolean active = true;

    boolean canLogin = (userAge >=18 && active==true) ? true : false;
    System.out.println(canLogin);


    int a =10;
    int b =200;
    int c =30;

    int big = ( a > b ) ? ( a > c ? a : b) : ( b > c ? b : c);
    System.out.println(big);


}