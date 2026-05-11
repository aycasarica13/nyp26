package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends Hesap {
	private String hesapTuru;
	
	public VadesizHesap(double bakiye) {
		super(bakiye);
        this.hesapTuru = "Vadesiz";}
	
	public void paraTransferi(Hesap aliciHesap, Hesap gonderenHesap, double miktar) {
        if (gonderenHesap.getBakiye() >= miktar) {
            gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);
            System.out.println(miktar + " TL transfer işlemi başarıyla gerçekleşti.");}
        else {
            System.out.println("Yetersiz bakiye! Transfer gerçekleştirilemedi.");}}

	public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
		if (this.getBakiye() >= miktar) {
			this.setBakiye(this.getBakiye() - miktar);
			kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
			System.out.println("Kredi kartı borcu ödeme işlemi başarıyla gerçekleşti.");}
		else {
            System.out.println("Hesabınızda borç ödemesi için yeterli bakiye bulunmamaktadır.");}}
	
	public String getHesapTuru() {
        return hesapTuru;}
    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;}
    
    @Override
    public String toString(){
    	return super.toString() + ", Hesap Türü: " + hesapTuru;}
    
    public static void main(String[] args) {
        VadesizHesap vadesiz1 = new VadesizHesap(3000.0);
        VadesizHesap vadesiz2 = new VadesizHesap(500.0);

        System.out.println("=== HESAP BİLGİLERİ ===");
        System.out.println("1. Hesap: " + vadesiz1.toString());
        System.out.println("2. Hesap: " + vadesiz2.toString());
        System.out.println("--------------------------------------\n");

        System.out.println("İŞLEM: 1200 TL Transfer Başlatılıyor...");
        vadesiz1.paraTransferi(vadesiz2, vadesiz1, 1200.0);
        
        System.out.println("1. Hesap Yeni Bakiye: " + vadesiz1.getBakiye() + " TL");
        System.out.println("2. Hesap Yeni Bakiye: " + vadesiz2.getBakiye() + " TL");
        System.out.println("--------------------------------------\n");

        System.out.println("İŞLEM: 5000 TL Transfer Deneniyor...");
        vadesiz1.paraTransferi(vadesiz2, vadesiz1, 5000.0);
    }}