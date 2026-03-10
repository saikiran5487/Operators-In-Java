//if Statement

class Ifstatement {
    public static void main(String[] args) {

        int age = 20;

        if(age >= 18){
            System.out.println("Eligible to vote");
        }
    }
}

//if - else Statement

class IfElse {
    public static void main(String[] args) {

        int number = 5;

        if(number % 2 == 0){
            System.out.println("Even Number");
        }
        else{
            System.out.println("Odd Number");
        }
    }
}

// if-else-if Ladder

class Grade {
    public static void main(String[] args) {

        int marks = 75;

        if(marks >= 90){
            System.out.println("Grade A");
        }
        else if(marks >= 60){
            System.out.println("Grade B");
        }
        else{
            System.out.println("Grade C");
        }
    }
}

//Nested if(if inside if)
class NestedIf {
    public static void main(String[] args) {

        int age = 20;
        boolean id = true;

        if(age >= 18){
            if(id){
                System.out.println("Allowed to vote");
            }
        }
    }
}

//Switch Case
class SwitchCase {
    public static void main(String[] args) {

        int day = 3;

        switch(day){
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid Day");
        }
    }
}