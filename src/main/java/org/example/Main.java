package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("İdman Programına Hoşgeldiniz.");
        String idmanlar = "Geçerli Harwkwtler..." +
                "Burpeen\n"+
                "Pushup\n"+
                "Situp\n"+
                "Squad";
        System.out.println(idmanlar);
        System.out.println("İdman Oluşturun.");
        System.out.println("Burpee Sayısını Giriniz,:");
        int burpee =scanner.nextInt();
        System.out.println("Pushup Sayısını Giriniz:");
        int pushup = scanner.nextInt();
        System.out.println("Situp Sayısını Giriniz:");
        int situp = scanner.nextInt();
        System.out.println("Squat Sayısını Giriniz:");
        int squat=scanner.nextInt();
        scanner.nextLine();


        Idman idman = new Idman(burpee,pushup,situp,squat);

        while (idman.idmanBittiMi()==false){
            System.out.println("Hareket Türünü Giriniz.(Burpee,Pushup,Situp,Squad)");
            String tur= scanner.nextLine();
            System.out.println("Bu Hareketten Kaç Adet Yapacağınızı Giriniz.");
            int sayi = scanner.nextInt();
            scanner.nextLine();
            idman.hareketYap(tur,sayi);



        }
        System.out.println("İdmanı Başarıyla Tmamladınız.");








    }
}