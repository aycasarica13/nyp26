package com.bank.app.people;

public class Kisi {
	private String ad;
	private String soyad;
	private String email;
	private int telefonNumarasi;
	
	public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
		this.ad=ad;
		this.soyad=soyad;
		this.email=email;
		this.telefonNumarasi=telefonNumarasi;}
	
	public String getAd(){
		return ad;}
	public void setAd(String ad){
		this.ad=ad;}
	
	public String getSoyad(){
		return soyad;}
	public void setSoyad(String soyad){
		this.soyad=soyad;}
	
	public String getEmail(){
		return email;}
	public void setEmail(String email){
		this.email=email;}
	
	public int getTelefonNumarasi(){
		return telefonNumarasi;}
	public void setTelefonNumarasi(int telefonNumarasi){
		this.telefonNumarasi=telefonNumarasi;}
	
	//bilgileri  yazdırmak için
	@Override
	public String toString(){
		return "Ad: "+ad+ ", Soyad: "+soyad+", Email:"+email+", Telefon Numarası:"+telefonNumarasi;}
	
	public static void main(String[] args) {
        Kisi testKisi = new Kisi("Zehra", "Yasa", "zehrayasa12@gmail.com", 5551234);

        System.out.println("=== KİŞİ SINIFI TESTİ ===");
        //toString metodu test
        System.out.println("Bilgiler: " + testKisi.toString());

        //Setter metodu test
        System.out.println("\nEmail güncelleniyor...");
        testKisi.setEmail("zehrayasa.yeni@gmail.com");
        
        //Getter ile kontrol
        System.out.println("Yeni Email: " + testKisi.getEmail());}}