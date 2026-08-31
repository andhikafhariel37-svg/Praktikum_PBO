/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author User
 */
public class Buku {
    String judul;
    String penulis;
    int tahunTerbit;
    
    // Constructor
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
    
    public void tampilkanInfo () {
        System.out.println("Judul :" + this.judul);
        System.out.println("Penulis :" + this.penulis);
        System.out.println("Tahun Terbit :" + this.tahunTerbit);
    }
}
