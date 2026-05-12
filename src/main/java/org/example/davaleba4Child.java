package org.example;

public class davaleba4Child extends davaleba4 {
    @Override
    void prntln() {
        System.out.println("ლეკვი ლომისა სწორია ");
    }
        public String flowerName;
        String animalName;
        private int Salary;
    public void setSalary(int salary) {   // public setter
        this.Salary = salary;

        System.out.println("შენი ხელფასია " + salary);
    }


        public void setScore ( int studentScore1){
            if (studentScore1 >= 90) {
                System.out.println("თქვენ მიიღებთ A დონის სერტიფიკატს");
            } else {
                System.out.println("თქვენ აიღებთ სერტიფიკატს");
            }

        }
    }
