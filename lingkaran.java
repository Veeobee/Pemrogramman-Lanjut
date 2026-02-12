/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nheritance;

/**
 *
 * @author LENOVO
 */
class lingkaran extends bidangDuaDimensi {
    protected double radius;
    
    public lingkaran(String nama, double radius){
        super(nama);
        this.radius = radius;
    }
    
    @Override
    public double luas(){
        return Math.PI*radius*radius;
    }

}
