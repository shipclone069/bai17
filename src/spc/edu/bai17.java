/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author ADMIN
 */
public class bai17 {
    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("chuong trinh tinh tong cac so chan va le");
        
        System.out.println("tong chan sotinhgt ="+ Tongchan(5));
        System.out.println("tong le sotinhgt ="+ Tongle(5));
    }
    public static double Tongchan (int so) {
        double tong = 0;
        for(int i=0; i<= so;i++) {
            if(1%2==0) {
                tong +=i;
            }
        }
        return tong;
    }
    public static double Tongle(int so) {
        double tong = 0;
        for(int i=0; i<= so;i++) {
            if(1%2==0) {
                tong +=i;
            }
        }
        return tong;
    }
}
