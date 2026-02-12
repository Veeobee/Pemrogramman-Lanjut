/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nheritance;

/**
 *
 * @author LENOVO
 */
abstract class bidangDuaDimensi {
    protected String nama;
   
    public bidangDuaDimensi(String nama){
        this.nama = nama;
    }
    
    public void info(){
        System.out.println("Nama Atribut: "+nama);
    }
    
    public abstract double luas();
    
}
