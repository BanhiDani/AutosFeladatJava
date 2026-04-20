/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import oop.Auto;

import java.util.Scanner;
public class ProgramIndito {
    static Scanner scan = new Scanner("");
    public static void main(String[] args) {
        
        Auto kocsi = new Auto();
        String autoNyom = "";
        String autoJel = "🚗";
        allapot(kocsi);
        System.out.println("------------------");
        System.out.println(autoNyom + autoJel);
        if(kocsi.getMotor()){
        System.out.println("a) Tovabb");
        System.out.println("b) Leallit");
        }else{
            System.out.println("a) Tankolas");
            System.out.println("b) Beindit");
        }
        System.out.println("Valasszon a fenti pontok kozul: ");
        String input = scan.nextLine();
        if(kocsi.getMotor()){
            if("a".equals(input)){
                kocsi.megy();
                autoNyom += "_";
            }else if("b".equals(input)){
                kocsi.indito();
            }
        }else{
            if(input == "a"){
                kocsi.tankolas();
            }else if(input == "b"){
                kocsi.indito();
            }
        }
        
        
        
        
        
        
    }

    private static String allapot(Auto kocsi) {
        String allapot1 = kocsi.getMotor() ? "Be van inditva a motor!" : "Le van allitva a motor!";
        String allapot2 = "\nTank: ";
        allapot2 += kocsi.getTank() ? "Teli" : "Ures";
        
        return allapot1 + allapot2;
    }
}
