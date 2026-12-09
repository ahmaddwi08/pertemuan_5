/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author LENOVO
 */
public class rekeningKonstruktor {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double saldo;
    
    //contruktor rekening
    public rekeningKonstruktor(String noRek, String nama, double saldo) {
        this.nomorRekening = noRek;
        this.namaPemilik = nama;
        this.saldo = saldo;
    }
}
//Class turunan
 class rekeningTabunganAnank extends rekeningKonstruktor {
    private double bunga;
    
    //contruktor yang memanggil konstruktor superclass
    public rekeningTabunganAnank(String noRek, String nama, double saldo,double bunga) {
    super(noRek, nama, saldo);  //memanggil constructor rekening
    this.bunga = bunga;
    }
}