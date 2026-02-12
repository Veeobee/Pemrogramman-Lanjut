/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nheritance;

/**
 *
 * @author LENOVO
 */
public class App {
    public static void main(String[] args) {
        
        bujurSangkar bS = new bujurSangkar("Bujursangkar", 4);
        lingkaran l = new lingkaran("lingkaran", 7);
        
        bS.info();
        System.out.println("Luas: "+ bS.luas());
        
        l.info();
        System.out.println("Luas: "+l.luas());
    }
    
}
