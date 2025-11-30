public class Main4 {
    public static void main() {



//         if (clientAge > 6 && clientAge <= 18) {
//             System.out.println("მომხმარებელს შეუძლია აიღოს მოსწავლის ბარათი");
//         }
//
//         if (clientAge > 19 && clientAge <=24 ) {
//             System.out.println("მომხმარებელს შეუძლია აიღოს სტუდენტური ბარათი");
//
//         }
//
//         if (clientAge > 25 && clientAge <= 64  ) {
//             System.out.println("მომხმარებელს შეუძლია აიღოს ბიზნეს ბარათი");
//         }
//
//
//         if (clientAge > 63) {
//             System.out.println("მომხმარებელს შეუძლია აიღოს საპენსიო ბარათი");
//
//         }
//
//         else {
//             System.out.println( "მომხმარებლის ასაკი არ ერგება არც ერთ მითითებულ ასაკის ჯგუფს და მასზე არ გაიცემა ბარათი");
//         }  ბედავს ორს შედეგს რადგან else ეკუთვნის მხოლოდ ბოლოს პირობას


//        String clientName = "თამარ ფოლადიშვილი";
//        int clientAge = 0;
//        boolean clientWork = true;
//        int clientProfit = 10000;
//
//        if (clientAge >= 6 && clientAge <=18) {
//            System.out.println("მოსწაბლის ბარათი");
//        }
//
//        else if (clientAge >=19 && clientAge <=24) {
//            System.out.println("სტუდენტის ბარათი");
//        }
//
//        else if (clientAge >=25 && clientAge <=64) {
//            System.out.println( "ბიზნეს ბარათი");
//        }
//
//        else if (clientAge >64) {
//            System.out.println("საპენსიო ბარათი");
//        }
//
//        else {
//            System.out.println("ვერ გახსნის ბარათს");
//        }



//        int studentScore = 100;
//
//        if (studentScore >=70 && studentScore < 80 ) {
//            System.out.println('C');
//        }
//
//        if (studentScore >= 80 && studentScore < 90 ) {
//            System.out.println('B');
//        }
//
//        if (studentScore >=90 && studentScore <=100) {
//            System.out.println('A');
//        }
//        else {
//            System.out.println("არ გადაეცემა სერთიფიკატი");
////        }
//
//        int customerAge = 8;
//        int minAge = 18;
//
//
////        if (customerAge >= minAge) {
////            System.out.println("გაიცემა სესხი");
////        }
////        else {
////            System.out.println("არ გაიცემა სესხი");
////        }
//
//        ///String str = (customerAge >= minAge) ? "გაიცემა სესხი" :"არ გაიცემა სესხი";
//
//        ///System.out.println(str);


//        int number = 22;
//
//        char type = (number % 2 ==0)?'A' :'B';
//        System.out.println(type);
//
//        int score2=876567;
//
//        String SDF = (score2 >= 90 ) ? "A" :
//                     (score2 >= 80) ? "B" :
//                             (score2 >= 70) ? "C" :
//                                     (score2 >= 0 ) ? "F" :
//                                     "არასწორი ქულა";
//        System.out.println(SDF);
//
//
//

//        String file = "document.jpg";
//
//        String fileType = (file.toLowerCase().endsWith("pdf")) ? "PDF" :
//                (file.toLowerCase().endsWith("docx")) ? "DOCX" :
//                        (file.toLowerCase().endsWith("jpg")) ? "JPG" :
//                        "უცნობი ფორმატი" ;
//
//        System.out.println(fileType);

        String day = "ხუთშაბათი";

        switch (day){
            case "ორშაბათი" :
                System.out.println("პირველი სამუშაო დღე ");
                break;

            case "სამშაბათი" :
                System.out.println("მეორე სამუშაო დღე ");
                break;

            case "ოთხშაბათი" :
                System.out.println("მესამე სამუშაო დღე ");
                break;

            case "ხუთშაბათი" :
                System.out.println("მეოთხე სამუშაო დღე ");
                break;

            case "პარასკევი" :
                System.out.println("მეხუთე სამუშაო დღე ");
                break;

            default:
                System.out.println("შაბათ-კვირა");



    }
    }
}
