/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nheritance;

/**
 *
 * @author LENOVO
 */
class bujurSangkar extends bidangDuaDimensi {
    protected double sisi;
    
    public bujurSangkar(String nama, double sisi){
        super(nama);
        this.sisi = sisi;
    }

    @Override
    public double luas(){
        return sisi*sisi;
    }
    
}
