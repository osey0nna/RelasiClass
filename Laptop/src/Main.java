/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hayun
 */
class Main {
    public static void main(String[] args){
        Processor p = new Processor("Intel P4" , 3, 1.8);
        Laptop l = new Laptop ("Toshiba", p);
        l.tampilData();
        
        Laptop l1 = new Laptop ("Asus Tuf Gaming A15", new Processor("AMD Ryzen 7", 2.2, 1.6));
        l1.tampilData();
    }
}
