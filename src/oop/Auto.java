/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop;

/**
 *
 * @author BánhidiDániel(SZF_N_
 */
public class Auto {

private boolean tank, motor;

    public Auto(boolean tank, boolean motor) {
        this.tank = tank;
        this.motor = motor;
    }

    public Auto() {
       this(false, false);
    }

    public boolean getTank() {
        return tank;
    }

    public boolean getMotor() {
        return motor;
    }
    
    

    public String megy(){
        if(tank){
        setTank();
        return "_";
        }else{
            return "A továbbjutáshoz üzemanyag szükséges!";
        }
    }
    
    public void tankolas(){
        if (!motor && !tank){
            setTank();
    }
}
    
    public void indito(){
        motor = !motor;
    }
    
    public void setTank(){
        tank = !tank;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + (this.tank ? 1 : 0);
        hash = 29 * hash + (this.motor ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Auto other = (Auto) obj;
        if (this.tank != other.tank) {
            return false;
        }
        return this.motor == other.motor;
    }
    
    

    @Override
    public String toString() {
        return "Auto{" + "tank=" + tank + ", motor=" + motor + '}';
    }
    
    
    
}
