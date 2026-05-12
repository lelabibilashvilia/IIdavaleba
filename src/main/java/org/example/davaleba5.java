package org.example;
//შექმენით კლასი, რომელსაც ეყოლება 3 მშობელი ინტერფეისების სახით.
// სამივე ინტერფეისში აღწერეთ მინიმუმ ერთი მეთოდი, რომლებსაც შემდეგ შვილ კლასში გაუკეთებთ ოვერრაიდინგს.
// ბოლოს main -ში შექმენი შვილი კლასის ობიექტი და დარწმუნდი რომ ოვერრაიდინგი წარმატებით მუშაობს
public class davaleba5 implements interface1, Interface2, Interface3 {
    @Override
    public void printGrade(String a) {
        System.out.println(" შენი ფილალური ქულა არის " + a);

    }

    @Override
    public void sum(int x, int y) {
        System.out.println(x + y);
    }

    @Override
    public void hello(String x) {
        System.out.println(x);
    }
}




