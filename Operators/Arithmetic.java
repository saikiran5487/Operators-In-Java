package Operators;

class Arithmetic{
    public static void main(String[] args) {
        int a=10;
        int b=2;

        System.out.println("Addition = "+(a+b));
        System.out.println("Substraction = "+(a-b));
        System.out.println("Multipication = "+(a*b));
        System.out.println("Division = "+(a/b));
    }
}

class Relational {
    public static void main(String[] args) {

        int a = 30;
        int b = 20;

        System.out.println((a==b));
        System.out.println((a != b));
        System.out.println((a > b));
        System.out.println((a < b));
        System.out.println((a >= b));
        System.out.println((a <= b));
    }
}


class Logical {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        System.out.println((a > 5) && (b > 15));
        System.out.println((a > 15) || (b > 15));
        System.out.println(!(a > b));
    }
}


