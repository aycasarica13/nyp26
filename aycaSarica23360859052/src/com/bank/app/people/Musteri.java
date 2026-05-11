package com.bank.app.people;

import com.bank.app.accounts.Hesap;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;

public class Musteri extends Kisi{ 
	private String musteriNumarasi;
	private ArrayList<Hesap> hesaplar;
	private ArrayList<KrediKarti> krediKartlari;

	public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
			super(ad, soyad, email, telefonNumarasi);
			this.hesaplar = new ArrayList<>();
	        this.krediKartlari = new ArrayList<>();
	        Random rand= new Random();
			this.musteriNumarasi = String.valueOf(100000 + rand.nextInt(900000));}
	
	public void hesapEkle(String hesapTuru, double baslangicBakiyesi){
		if (hesapTuru.equalsIgnoreCase("Vadesiz")) {
			hesaplar.add(new VadesizHesap(baslangicBakiyesi));}
		else if (hesapTuru.equalsIgnoreCase("Yatırım")) {
			hesaplar.add(new YatirimHesabi(baslangicBakiyesi));}}
	
	public void krediKartiEkle(double limit, double guncelBorc) {
        krediKartlari.add(new KrediKarti(limit, guncelBorc));}
	
	public void hesapSil(Hesap hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");} 
        else {
            hesaplar.remove(hesap);
            System.out.println("Hesap başarıyla silindi.");}}
	
	public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() > 0) {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız.");} 
        else {
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı başarıyla silindi.");}}
	
	public String getMusteriNumarasi() { 
		return musteriNumarasi; }
    public void setMusteriNumarasi(String mNo) { 
    	this.musteriNumarasi = mNo; }
    public ArrayList<Hesap> getHesaplar() { 
    	return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { 
    	return krediKartlari; }

    @Override
    public String toString() {
        return super.toString() + ", Müşteri No: " + musteriNumarasi;}
    
    public static void main(String[] args) {
        // 1. Yeni bir müşteri oluştur
        Musteri m = new Musteri("Zehra", "Yasa", "zehrayasa@gmail.com", 5551234);
        System.out.println("=== MÜŞTERİ KAYDI ===");
        System.out.println(m.toString());

        // 2. Hesap ve Kart Ekleme Testi
        System.out.println("\nHesaplar ve Kart tanımlanıyor...");
        m.hesapEkle("Vadesiz", 2500.0);
        m.hesapEkle("Yatirim", 0.0); 
        m.krediKartiEkle(15000.0, 500.0);

        System.out.println("Aktif Hesap Sayısı: " + m.getHesaplar().size());
        System.out.println("Aktif Kart Sayısı: " + m.getKrediKartlari().size());

        // 3. Hesap Silme Testi (Bakiyesi olan hesabı silmeye çalışalım)
        System.out.println("\nBakiye varken hesap silme denemesi:");
        m.hesapSil(m.getHesaplar().get(0)); // 2500 TL olan hesap

        // 4. Boş hesabı silme denemesi
        System.out.println("\nBoş hesabı silme denemesi:");
        m.hesapSil(m.getHesaplar().get(1)); // 0 TL olan yatırım hesabı
        
        System.out.println("Son durum aktif hesap sayısı: " + m.getHesaplar().size());}}
