package com.bank.app.accounts;
import java.util.Random;

public class Hesap {
	private String iban;
	private double bakiye;
	
	public Hesap(double bakiye) {
		this.bakiye=bakiye;
		
		Random rand= new Random();
		this.iban= "TR" + (100000 + rand.nextInt(900000));}
	
	public String getIban(){
        return iban;}
    public void setIban(String iban){
        this.iban = iban;}

    public double getBakiye(){
        return bakiye;}
    public void setBakiye(double bakiye){
        this.bakiye = bakiye;}
    
    @Override
    public String toString(){
        return "IBAN: " + iban + ", Bakiye: " + bakiye + " TL";}
   
    public static void main(String[] args) {
        Hesap h = new Hesap(500.0);
        System.out.println(h.toString());}}
