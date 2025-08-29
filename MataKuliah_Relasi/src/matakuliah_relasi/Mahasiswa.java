/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matakuliah_relasi;

/**
 *
 * @author hayun
 */
public class Mahasiswa {
    public String namaMhs;
    public MataKuliah[] mk;
    
    public Mahasiswa(){
    }
    
    public Mahasiswa(String nm, MataKuliah[] kul){
        namaMhs = nm;
        mk = kul;
    }
    
    public void tampilData(){
        System.out.println("Nama Mahasiswa = "+namaMhs);
        for (MataKuliah mk1 : mk) {
            mk1.tampilData();
        }
    }
}
