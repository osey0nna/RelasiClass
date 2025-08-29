/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matakuliah_relasi;

/**
 *
 * @author hayun
 */
public class MataKuliah {
    public String namaMk;
    public int sks;
    
    public MataKuliah(){
    }
    
    public MataKuliah(String na, int sK){
        namaMk = na;
        sks = sK;
    }
    
    public void tampilData(){
        System.out.println("Nama MK = " +namaMk);
        System.out.println("SKS = " + sks);
    }
}
