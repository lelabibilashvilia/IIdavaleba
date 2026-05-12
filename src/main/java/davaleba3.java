public class davaleba3 {
    //შექმენი int ტიპის მასივი მინიმუმ 6 ელემენტით, სადაც შეინახავ სტუდენტების ქულებს.
    // for ციკლით გადაუარე მასივის
    // ყოველ ელემენტს და დაბეჭდე მხოლოდ ის ქულები, რომელიც მეტი არის 75 -ზე. 2 ქულა
    public static void main(String[] args) {
        int[] studentScore = {43, 65, 87, 99, 100, 78, 75};

        for (int i = 0; i < studentScore.length; i++) {
            if (studentScore[i] <=75) {
                continue;
            }

            System.out.println(studentScore[i]);


        }

    }
}