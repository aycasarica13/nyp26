package com.bank.app.people;
import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi {
	private String personelID;
	private ArrayList<Musteri> musteriler;
	
	public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
		super(ad, soyad, email, telefonNumarasi);
		Random rand = new Random();
        
		this.personelID = "P" + (1000 + rand.nextInt(9000));
        this.musteriler = new ArrayList<>();}
	
	public String getPersonelID() {
		return personelID;}
	public void setPersonelID(String personelID){
		this.personelID=personelID;}
	
	public ArrayList<Musteri> getMusteriler(){
		return musteriler;}
	public void setMusteriler(ArrayList<Musteri> musteriler) {
		this.musteriler=musteriler;}
	
	@Override
    public String toString() {
        return super.toString() + ", Personel ID: " + personelID + 
        ", Sorumluluğundaki Müşteri Sayısı: " + musteriler.size();}
	
	public static void main(String[] args) {
	    BankaPersoneli testPersonel = new BankaPersoneli("Yaren", "Arslan", "arslanyaren@gmail.com", 555123);
	    System.out.println(testPersonel.toString());
	}}
	