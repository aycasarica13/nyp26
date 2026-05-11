package com.bank.app.cards;
import java.util.Random;

public class KrediKarti {
	private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;
    
    public KrediKarti(double limit, double guncelBorc) {
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanilabilirLimit = limit - guncelBorc;
        
        Random rand = new Random();
        this.kartNumarasi = String.valueOf(1000 + rand.nextInt(9000)) + " " +
                			String.valueOf(1000 + rand.nextInt(9000)) + " " +
                			String.valueOf(1000 + rand.nextInt(9000)) + " " +
                			String.valueOf(1000 + rand.nextInt(9000));}
    
    public String getKartNumarasi(){
        return kartNumarasi;}
    public void setKartNumarasi(String kartNumarasi) {
        this.kartNumarasi = kartNumarasi;}

    public double getLimit(){
        return limit;}
    public void setLimit(double limit) {
        this.limit = limit;
        this.kullanilabilirLimit=this.limit-this.guncelBorc;}
    
    public double getGuncelBorc(){
        return guncelBorc;}
    public void setGuncelBorc(double guncelBorc){
        this.guncelBorc = guncelBorc;
        this.kullanilabilirLimit=this.limit-this.guncelBorc;}
    
    public double getKullanilabilirLimit(){
    	return kullanilabilirLimit;}
    
    @Override
    public String toString() {
        return "Kart No: " + kartNumarasi + 
               ", Limit: " + limit + 
               ", Borç: " + guncelBorc + 
               ", Kullanılabilir Limit: " + kullanilabilirLimit;}
    
    public static void main(String[] args) {
        // (10000 limit, 2000 borç)
        KrediKarti kartim = new KrediKarti(10000.0, 2000.0);

        System.out.println("=== KREDİ KARTI TESTİ ===");
        System.out.println(kartim.toString());
        System.out.println("--------------------------------------");

        //Borç güncelleme (Borç artarsa limit düşmeli)
        System.out.println("İŞLEM: Borç 3500 TL'ye güncelleniyor...");
        kartim.setGuncelBorc(3500.0);
        System.out.println("Yeni Durum: " + kartim.toString());

        //Limit artış (Limit artarsa kullanılabilir limit artmalı)
        System.out.println("\nİŞLEM: Kart limiti 15000 TL yapılıyor...");
        kartim.setLimit(15000.0);
        System.out.println("Son Durum: " + kartim.toString());
    }}
