/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author LENOVO
 */
public class subclassGiro extends SuperClassRekening {
    
    private int Limit;
    
    public subclassGiro(String noRek, String nama, int saldo, int limit){
        
    super(noRek, nama, saldo);
    
    this.Limit = limit;
    
    }
    
    @Override
    public int tarik(int jumlah){
        if(jumlah > 0 && jumlah <= Limit && saldo >= jumlah){
            saldo-= jumlah;
            }else {
                System.out.println("penarikan gagal : melebihi limit");
            }
        return jumlah;
    }
        public int getLimit(){
            return Limit;
        }
    
    
}
