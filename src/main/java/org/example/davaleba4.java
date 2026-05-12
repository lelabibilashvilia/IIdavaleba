package org.example;

abstract class davaleba4 {

    //შექმენით აბსტრაქტული კლასი, სადაც გექნებათ როგორც ჩვეულებრივი მეთოდები,
    // ასევე აბსტრაქტული მეთოდებიც. შვილ კლასში განახორციელეთ მშობელი კლასის აბსტრაქტული მეთოდები.
    // ასევე შვილ კლასში შემოიტანეთ 3 ცვლადი, ერთი public, ერთი default, ერთი private.
    // შექმენით შვილი კლასის ობიექტი მეინში და და ამ private ცვლადს მიწვდით public setter

abstract void prntln();
void printStudentscore(int score){
    System.out.println(" შენი ქულა არის "+ score);

}

}
