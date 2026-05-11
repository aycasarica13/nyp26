package com.bank.app.service;

import com.bank.app.accounts.Hesap;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.people.Musteri;

public class BankaService {
	public void paraYatir(Hesap hesap, double miktar) {
        if (miktar > 0) {
            hesap.setBakiye(hesap.getBakiye() + miktar);
            System.out.println(miktar + " TL hesaba yatırıldı. Güncel Bakiye: " + hesap.getBakiye());}
        else{
            System.out.println("Geçersiz miktar yatırılamaz.");}}
	
	public void hesapAc(Musteri musteri, String hesapTuru, double baslangicBakiyesi){
        musteri.hesapEkle(hesapTuru, baslangicBakiyesi);
        System.out.println(musteri.getAd() + " adına yeni bir " + hesapTuru + " hesap açıldı.");}
	
	public void transferYap(VadesizHesap kaynakHesap, Hesap aliciHesap, double miktar) {
        kaynakHesap.paraTransferi(aliciHesap, kaynakHesap, miktar);}
	
	public static void main(String[] args) {
        BankaService servis = new BankaService();

        // 1. Müşteri ve hesaplarını hazırlayalım
        Musteri m1 = new Musteri("Ayça", "Sarıca", "aycasarica@gmail.com", 5559988);
        servis.hesapAc(m1, "Vadesiz", 1000.0);
        
        Musteri m2 = new Musteri("Mehmet", "Can", "mehmetcan@gmail.com", 5551122);
        servis.hesapAc(m2, "Vadesiz", 200.0);

        System.out.println("\n--- İşlem Öncesi Bakiyeler ---");
        System.out.println("Ayça: " + m1.getHesaplar().get(0).getBakiye());
        System.out.println("Mehmet: " + m2.getHesaplar().get(0).getBakiye());

        // 2. Para Yatırma Testi
        System.out.println("\n--- Para Yatırma İşlemi ---");
        servis.paraYatir(m1.getHesaplar().get(0), 500.0);

        // 3. Transfer Testi
        System.out.println("\n--- Transfer İşlemi (Ayça -> Mehmet 300 TL) ---");
        VadesizHesap aycaVadesiz = (VadesizHesap) m1.getHesaplar().get(0);
        servis.transferYap(aycaVadesiz, m2.getHesaplar().get(0), 300.0);

        System.out.println("\n--- Son Durum ---");
        System.out.println("Ayça Yeni Bakiye: " + m1.getHesaplar().get(0).getBakiye());
        System.out.println("Mehmet Yeni Bakiye: " + m2.getHesaplar().get(0).getBakiye());
    }}
