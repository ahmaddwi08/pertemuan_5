/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author LENOVO
 */
public class main_Inheritance {
    public static void main(String[] args) {
        SubclassRekeningTabungan tabunganDwi = new SubclassRekeningTabungan("2001", "dwi", 1200000,2.5);
        
        
        System.out.println("rekening tabungan");
        System.out.println("no rekening : " + tabunganDwi.nomorRekening);
        System.out.println("nama pemilik : " + tabunganDwi.namaPemilik);
        System.out.println("saldo : " + tabunganDwi.saldo);
        System.out.println("bunga : " + tabunganDwi.getBunga());
        System.out.println("tarik : " + tabunganDwi.tarik(20000));
        System.out.println("saldo sekarang : " + tabunganDwi.saldo);
        System.out.println("setor : " + tabunganDwi.setor(50000));
        System.out.println("saldo akhir : " + tabunganDwi.saldo);
        
        System.out.println();
        
        subclassGiro girositi = new subclassGiro("2234", "Siti", 3000000, 5000000);
        
        System.out.println("Rekening Giro");
        System.out.println("no Rekening  : " + girositi.nomorRekening);
        System.out.println("nama Pemilik : " + girositi.namaPemilik);
        System.out.println("Saldo        : " + girositi.saldo);
        System.out.println("Limit        : " + girositi.getLimit());
        System.out.println("Tarik        : " + girositi.tarik(200000));
        System.out.println("Saldo sekarang : " + girositi.saldo);
        System.out.println("Setor        : " + girositi.setor(800000));
        System.out.println("Saldo akhir  : " + girositi.saldo);    
       
    }
    
}
