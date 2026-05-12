package org.example;
//შექმენით კლასი სადაც განახორციელებთ ოვერლოადინგს.
// ამ კლასში შექმენით ორი მეთოდი, void -იანი, არა სტატიკური და თან პარამეტრიანი.
// პირველმა მეთოდმა int ტიპის მასივი მიიღოს არგუმენტად, for ციკლით გადაურბინოს
// მასივის ელემენტს და დაბეჭდოს ყოველი მათგანი. მეორე მეთოდმა String ტიპის მასივი
// მიიღოს არგუმენტად, for ციკლით გადაურბინოს მასივის ელემენტს და დაბეჭდოს ყოველი მათგანი.
// შემდეგ შექმენით ამ კლასის ობიექტი, გამოიძახეთ
// ორივე მეთოდი, ერთს გადაეცით int ტიპის მასივი არგუმენტად, მეორეს String ტიპის მასივი
public class davaleba6 {

    void printOverloading(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }

    void printOverloading(String[] symbol) {
        for (int i = 0; i < symbol.length; i++) {
            System.out.println(symbol[i]);
        }
    }

    public static void main(String[] args) {
        davaleba6 object5 = new davaleba6();

        int[] numbers = {1, 345, 456, 657, 76878};
        String[] symbol = {"იყო", "არაბეთს", "როსტევან", "მეფე", "ღმრთისაგან", "სვიანი"};

        object5.printOverloading(numbers);
        object5.printOverloading(symbol);
    }
}
