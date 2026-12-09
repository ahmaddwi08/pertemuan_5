/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author LENOVO
 */
public class SuperClassRekening {
    // Atribut ( umum untuk semua jenis rekening)
    protected String nomorRekening;
    protected String namaPemilik;
    protected double saldo;
    
    //contructor super class rekening
    public SuperClassRekening(String noRek, String nama, int saldo){
        this.nomorRekening =noRek;
        this.namaPemilik =nama;
        this.saldo = saldo;
    }
    // Method (umum)
    public int setor(int jumlah){
        saldo += jumlah;
        return jumlah;
    }
    public int tarik(int jumlah) {
    if(jumlah <= saldo){
        saldo -= jumlah;
        }else {
        System.out.println(" Saldo tidak mencukupi!");
        }
        return jumlah;
    }
    public double getSaldo() {
        return saldo;}

}

