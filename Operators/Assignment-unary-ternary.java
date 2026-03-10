package Operators;

class Assignment {
    public static void main(String[] args) {

        int a = 10;

        a += 5;
        System.out.println("After += : " + a);

        a -= 3;
        System.out.println("After -= : " + a);

        a *= 2;
        System.out.println("After *= : " + a);

        a /= 4;
        System.out.println("After /= : " + a);
    }
}


class Unary {
    public static void main(String[] args) {

        int a = 5;

        System.out.println("Original value: " + a);

        a++;
        System.out.println("After Increment: " + a);

        a--;
        System.out.println("After Decrement: " + a);
    }
}


class Ternary {
    public static void main(String[] args) {

        int a = 30;
        int b = 20;

        System.out.println((a==b)? "a is equal to b" : "a is not equal to b");
        System.out.println((a != b)? "a is not equal to b" : 0 );
        System.out.println((a > b)? "a is greater than b " : " b is greater than a");
        System.out.println((a < b)? "a is smaller than b" : " b is smaller tha a");
        System.out.println((a >= b)? "b is greater than a" : "a equals to b");
        System.out.println((a <= b)? "a is smaller than b" : " a equals to b");
    }
}