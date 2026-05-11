package com.bank.app.accounts;

public class YatirimHesabi extends Hesap{
	private String hesapTuru;
	
	public YatirimHesabi(double bakiye){
        super(bakiye);
        this.hesapTuru = "Yatirim";}
	
	public void paraEkle(double miktar){
        if (miktar > 0){
            this.setBakiye(this.getBakiye() + miktar);
            System.out.println(miktar + " TL yatırım hesabına eklendi. Güncel bakiye: " + this.getBakiye());} 
        else{
            System.out.println("Geçersiz miktar!");}}
	
	public void paraCek(double miktar){
        if (this.getBakiye() >= miktar){
            this.setBakiye(this.getBakiye() - miktar);
            System.out.println(miktar + " TL yatırım hesabından çekildi. Kalan bakiye: " + this.getBakiye());} 
        else{
            System.out.println("Yetersiz bakiye! Yatırım hesabından çekim yapılamadı.");}}
	
	public String getHesapTuru(){
        return hesapTuru;}
    public void setHesapTuru(String hesapTuru){
        this.hesapTuru = hesapTuru;}
    
    @Override
    public String toString(){
        return super.toString() + ", Hesap Türü: " + hesapTuru;}
    
    public static void main(String[] args) {
        YatirimHesabi yatirimim = new YatirimHesabi(1000.0);

        System.out.println("=== YATIRIM HESABI TESTİ ===");
        System.out.println("Başlangıç: " + yatirimim.toString());
        System.out.println("--------------------------------------");

        yatirimim.paraEkle(500.0);

        yatirimim.paraCek(200.0);

        System.out.println("\n(Hata senaryosu deneniyor)");
        yatirimim.paraCek(2000.0);

        System.out.println("--------------------------------------");
        System.out.println("Son Durum: " + yatirimim.toString());
    }}
