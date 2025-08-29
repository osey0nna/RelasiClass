/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matakuliah_relasi;

/**
 *
 * @author hayun
 */
public class RelasiMahasiswa {
    public static void main(String[] args){
        MataKuliah mk1 = new MataKuliah("OOP", 7);
        MataKuliah mk2 = new MataKuliah("Basis Data", 7);
        MataKuliah mk3 = new MataKuliah("Bahasa Inggris", 7);
        MataKuliah mkArr[] = {mk1, mk2, mk3};
        Mahasiswa mhs = new Mahasiswa("Raisa", mkArr);
        mhs.tampilData();
    }
}
