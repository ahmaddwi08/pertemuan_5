/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author LENOVO
 */
public class SubclassRekeningTabungan extends SuperClassRekening {
    
    //atribut khusu untuk tabungan
    private double bunga; //dalam persen misal 2.5
    
    //konstruktor
    public SubclassRekeningTabungan(String noRek, String nama, int saldo, double bunga) {
        super(noRek, nama, saldo); //memanggil konstruktor
        this.bunga = bunga;
    }
    
    //method khusus :menghitung bunga
    public double hitungBunga() {
        return getSaldo() * (bunga /100);
    }
    
    //getter dan setter bunga
    public void setBunga(double bunga) {
        this.bunga = bunga;
    }
    public double getBunga(){
        return bunga;
    }
}
