package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // System.out.println("დავალება N4");
        davaleba4Child object1 = new davaleba4Child();
        object1.printStudentscore(21);
        davaleba4 object22 = new davaleba4() {
            @Override
            void prntln() {
                System.out.println("ძაღლი შინაური ცხოველია");
            }
        };
        object22.prntln();
        davaleba4Child object0 = new davaleba4Child();
                object0.setSalary(10000);
        System.out.println();

                // System.out.println("დავალება N5");
                davaleba5 object2 = new davaleba5();
                object2.printGrade("A");
                object2.sum(34, 45);
                davaleba5 object3 = new davaleba5();
                object3.hello("დილამშვიდობისაო");
        System.out.println();

                // System.out.println("დავალება N1");
                Student object7 = new Student();
                object7.name = " ქეთევან გაბისნოა ";
                object7.age = 35;
                object7.courseName = "ავტომატიზაციას";
                object7.printInfo();
                object7.printStudentInfo();
        System.out.println();
                // System.out.println("დავალება N2");
                animal object8 = new animal();
                object8.makeSound();
                dog object9 = new dog();
                object9.makeSound();
                cat object10 = new cat();
                object10.makeSound();


            }

}