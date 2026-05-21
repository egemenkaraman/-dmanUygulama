package org.example;

public class Idman {
   private int burpee_sayisi;
   private int pushup_sayisi;
   private int situp_sayısı;
   private int squat_sayisi;

    public Idman(int burpee_sayisi, int pushup_sayisi, int situp_sayısı, int squat_sayisi) {
        this.burpee_sayisi = burpee_sayisi;
        this.pushup_sayisi = pushup_sayisi;
        this.situp_sayısı = situp_sayısı;
        this.squat_sayisi = squat_sayisi;
    }

    public int getBurpee_sayisi() {
        return burpee_sayisi;
    }

    public void setBurpee_sayisi(int burpee_sayisi) {
        this.burpee_sayisi = burpee_sayisi;
    }

    public int getPushup_sayisi() {
        return pushup_sayisi;
    }

    public void setPushup_sayisi(int pushup_sayisi) {
        this.pushup_sayisi = pushup_sayisi;
    }

    public int getSitup_sayısı() {
        return situp_sayısı;
    }

    public void setSitup_sayısı(int situp_sayısı) {
        this.situp_sayısı = situp_sayısı;
    }

    public int getSquat_sayisi() {
        return squat_sayisi;
    }

    public void setSquat_sayisi(int squat_sayisi) {
        this.squat_sayisi = squat_sayisi;
    }
    public void hareketYap(String hareketTuru, int sayi){
        if (hareketTuru.equals("Burpee")){
            burpeeYap(sayi);
        } else if (hareketTuru.equals("Pushup")) {
            pushupYap(sayi);
            
        } else if (hareketTuru.equals("Situp")) {
            situpYap(sayi);
        } else if (hareketTuru.equals("Squat")) {
            squatYap(sayi);

        }
        else {
            System.out.println("Geçersiz Hareket Girdiniz!!!!!!");
        }
    }
    public void burpeeYap(int sayi){
        if (burpee_sayisi==0){
            System.out.println("Yapacak Burpee Kalmadı.");
        } else if (burpee_sayisi-sayi<0) {
            System.out.println("Hedeflediğin Burpee Sayısını Geçtin.Tebrikler!");
            burpee_sayisi=0;
            System.out.println("Kalan Burpee Sayısı : " + burpee_sayisi);

        }
        else {
            burpee_sayisi-=sayi;
            System.out.println("Kalan Burpee Sayısı : " +burpee_sayisi);

        }

    }
    public void pushupYap(int sayi){
        if (pushup_sayisi==0){
            System.out.println("Yapacak Pushup Kalmadı.");
        } else if (pushup_sayisi-sayi<0) {
            System.out.println("Hedeflediğin Pushup Sayısını Geçtin.Tebrikler!");
            pushup_sayisi=0;
            System.out.println("Kalan Pushup Sayısı : " + pushup_sayisi);

        }
        else {
            pushup_sayisi-=sayi;
            System.out.println("Kalan Pushup Sayısı : " +pushup_sayisi);

        }

    }
    public void situpYap(int sayi){
        if (situp_sayısı==0){
            System.out.println("Yapacak Situp Kalmadı.");
        } else if (situp_sayısı-sayi<0) {
            System.out.println("Hedeflediğin Situp Sayısını Geçtin.Tebrikler!");
            situp_sayısı=0;
            System.out.println("Kalan Situp Sayısı : " + situp_sayısı);

        }
        else {
            situp_sayısı-=sayi;
            System.out.println("Kalan Situp Sayısı : " +situp_sayısı);

        }

    }
    public void squatYap(int sayi){
        if (squat_sayisi==0){
            System.out.println("Yapacak Squat Kalmadı.");
        } else if (squat_sayisi-sayi<0) {
            System.out.println("Hedeflediğin Squat Sayısını Geçtin.Tebrikler!");
            squat_sayisi=0;
            System.out.println("Kalan Squat Sayısı : " + squat_sayisi);

        }
        else {
            squat_sayisi-=sayi;
            System.out.println("Kalan Squat Sayısı : " +squat_sayisi);

        }

    }
    public boolean idmanBittiMi(){
        return (burpee_sayisi==0) && (pushup_sayisi==0) && (situp_sayısı==0) && (squat_sayisi==0);
    }
}
