void main() {

    String Today = "სამშაბათი" ;

    switch (Today) {
        case "ორშაბათი":
            System.out.println("პირველი სამუშაო დღე");
            break;

        case "სამშაბათი":
            System.out.println("მეორე სამუშაო დღე");
            break;

        case "ოთხშაბათი":
            System.out.println("მესამე სამუშაო დღე");
            break;

        case "ხუთშაბათი":
            System.out.println("მეოთხე სამუშაო დღე");
            break;

        case "პარასკევი":
            System.out.println("მეხუთე სამუშაო დღე");
            break;

        default:
            System.out.println("დასვენების დღე");
    }



        int numbDay = 4;

    switch (numbDay) {
        case 1 :
            System.out.println("ორშაბათი");
            break;

        case 2 :
            System.out.println("სამშაბათი");
            break;

        case 3 :
            System.out.println("ოთხშაბათი");
            break;

        case 4 :
            System.out.println("ხუთშაბათი");
            break;

        case 5 :
            System.out.println("პარასკევი");
            break;

        case 6 :
            System.out.println("შაბათი");
            break;

        case 7 :
            System.out.println("კვირა");
            break;

        default:
            System.out.println("არავალიდური მონაცემი");


    }

    int monthNumb = 40;

    switch (monthNumb) {

        case 1 :
            System.out.println(" 2026 წელს იანვარი არის 31 დღით");
            break;

        case 2 :
            System.out.println(" 2026 წელს თებერვალი არის 28 დღით");
            break;

        case 3 :
            System.out.println(" 2026 წელს მარტი არის 31 დღით");
            break;

        case 4 :
            System.out.println(" 2026 წელს აპრილი არის 30 დღით");
            break;

        case 5 :
            System.out.println(" 2026 წელს მაისი არის 31 დღით");
            break;

        case 6 :
            System.out.println(" 2026 წელს ივნისი არის 30 დღით");
            break;

        case 7 :
            System.out.println(" 2026 წელს ივლისი არის 31 დღით");
            break;

        case 8 :
            System.out.println(" 2026 წელს აგვისტო არის 31 დღით");
            break;

        case 9 :
            System.out.println(" 2026 წელს სექტემბერი არის 30 დღით");
            break;

        case 10 :
            System.out.println(" 2026 წელს ოქტომბერი არის 31 დღით");
            break;
            
        case 11:
            System.out.println(" 2026 წელს ნოემბერი არის 30 დღით");
            break;

        case 12 :
            System.out.println(" 2026 წელს დეკემბერი არის 31 დღით");
            break;

            
    }

    char howYouFeel = 'A' ;

    switch (howYouFeel) {

        case 'A' :
            System.out.println("Excellent");
            break;

        case 'B' :
            System.out.println("Good");
            break;

        case 'C' :
            System.out.println("Average");
            break;

        case 'D' :
            System.out.println("Poor");

        case 'F' :
            System.out.println("Fail");
            break;

        default:
            System.out.println("not valid data");
    }









}