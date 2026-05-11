package com.bank.app.main;

import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Musteri;
import com.bank.app.service.BankaService;

public class Main {
	public static void main(String[] args) {
        BankaService bankaService = new BankaService();

        BankaPersoneli personel = new BankaPersoneli("Ayça", "Sarıca", "aycasarica10@gmail.com", 5551234);
        System.out.println("Sisteme Giriş Yapan Personel: " + personel.getAd() + " " + personel.getSoyad());

        Musteri Dilara = new Musteri("Dilara", "Say", "dilarasay@gmail.com", 5329876);
        personel.getMusteriler().add(Dilara);
        System.out.println("\n--- Yeni Müşteri Oluşturuldu ---");
        System.out.println(Dilara.toString());

        bankaService.hesapAc(Dilara, "Vadesiz", 0.0);
        bankaService.hesapAc(Dilara, "Yatirim", 500.0);
}}
