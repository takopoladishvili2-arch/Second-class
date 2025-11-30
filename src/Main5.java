void main() {
    int clientAge = 19;

    if (clientAge >= 18) {
        System.out.println("შეიძლება");
    }
    else {
        System.out.println("არ შეიძლება ალკოჰოლის მიყიდვა");
    }

    int number = 17;

    if (number % 2 ==0) {
        System.out.println("ლუწია");
    }
else  {
        System.out.println("კენტია");
    }


int number1 = -3;

if (number1 >0){
    System.out.println("დადებითია");
}
else if (number1 <0){
    System.out.println("უარყოფითი");
}
else {
    System.out.println("ნულია");
}



    int score = 87;

    if (score >= 90 && score <= 100) {
        System.out.println("A");
    } else if (score >= 80 && score <= 89) {
        System.out.println("B");
    } else if (score >= 70 && score <= 79) {
        System.out.println("C");
    } else if (score >= 60 && score <= 69) {
        System.out.println("D");
    } else if (score < 60 && score >=0) {
        System.out.println("F");
    }
    else {
        System.out.println("მოწოდებული ქულა არასწორია");
    }



    int t = 16;

    if (t < 0) {
        System.out.println("ყინვაა");
    }
    else if (t >=0 && t <=15) {
        System.out.println("ცივა");
    }
    else if (t >=16 && t<=25) {
        System.out.println("ნორმალურია");
    }
    else if (t >=26 && t<=35) {
        System.out.println("ცხელა");
    }
    else {
        System.out.println("ძალიან ცხელა");
    }


    int cashedAmount = 1200;

    if (cashedAmount < 500 && cashedAmount >0) {
        System.out.println("0%");

    }
    else if (cashedAmount >=500 && cashedAmount<1000){
        System.out.println("1%");
    }
    else if (cashedAmount >=1000 && cashedAmount < 5000 ) {
        System.out.println("2%");
    }
    else if (cashedAmount >= 5000 &&  cashedAmount >0) {
        System.out.println("3%");
    }
    else  {
        System.out.println("data is not correct");
    }

int age = 45;
    boolean isStudent = false;
    boolean isEmployee = false;

    if (age >=18 && age <=24 && isStudent == true ) {
        System.out.println("სტუდენტურ ბარათს მიიღებს");
    }

    else if (age >=7 && age <18) {
        System.out.println("მოსწავლის ბარათს მიიღებს");
    }

    else if (age >=25 && age <=60 && isEmployee == true) {
        System.out.println("პენსიონერის ეკუთვნის ბარათი");
    }

    else {
        System.out.println("არ ერგება");
    }

   String file = "document.pdf";

   if (file.endsWith("PDF")) {
       System.out.println("ეს არის pdf ფაილი");
   }

   else if (file.endsWith("DOCX")) {
       System.out.println("ეს არის DOCX ფაილი");
   }

   else if (file.endsWith("JPG")) {
       System.out.println("ეს არის JPG ფაილი");
   }

   else {
       System.out.println("უცნობი ფორმატი");
   }




}

