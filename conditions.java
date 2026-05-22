// String grade = (marks >= 90) ? "A" :
//                (marks >= 75) ? "B" :
//                (marks >= 60) ? "C" :
//                (marks >= 50) ? "D" : "F";   
//  shortcut option

class conditions {

    public static void main(String[] args) {
        int marks = 95;
        String grade;

        if (marks >= 90) {
            grade = "A";
        } else if (marks >= 75) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if (marks >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.print("Grade:" + grade);
    }
}

class matchingelement {

    public static void main(String[] args) {
        int day = 6;
        String dayname;

        switch (day) {
            case 1:
                dayname = "monday";
                break;
            case 2:
                dayname = "tuesday";
                break;
            case 3:
                dayname = "wednesday";
                break;
            case 4:
                dayname = "thursday";
                break;
            case 5:
                dayname = "friday";
                break;
            case 6:
                dayname = "satuday";
                break;
            default:
                dayname = "weekend";
                break;
        }

        System.out.print(dayname);
    }
}
