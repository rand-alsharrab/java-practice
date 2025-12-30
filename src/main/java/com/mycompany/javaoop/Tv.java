/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

public class Tv {
    private int channel;
    private int VolumelLevel;
    private boolean ON;

    public Tv(){
        this.VolumelLevel=3;
        this.channel=1;
        this.ON= false;
    }
    public void TurnOn(){
        this.ON=true;
    }
    public void TurnOff(){
        this.ON=false;
    }

    public void setChannel(int newChannel) {
        if(newChannel >=1 && newChannel<=120){
            this.channel=newChannel;
        }
    }

    public void setVolume(int newVolume) {
        
        if(newVolume >= 1 && newVolume <=7 ){
            this.VolumelLevel = newVolume;
        }
    }

    public void SetAll(int newChannel , int newVolume1 ){
        setChannel(newChannel);
        setVolume(newVolume1);
        
    } 
    public void channelUp(){
        if ( this.ON && this.channel < 120){
        this.channel++;   
        }
    }
    public void channelDown(){
        if(this.ON && this.channel >1 ){
            this.channel--;
        }
    }
    public void volumUp(){
       if (this.ON && this.VolumelLevel < 7 ){
        this.VolumelLevel++;
       }
    }
    public void volumeDoun(){
        if (this.ON && this.VolumelLevel > 1){
            this.VolumelLevel--;
    }    
    }
    @Override
    public String toString() {
        return "Tv{" + "channel=" + channel + ", VolumelLevel=" + VolumelLevel + ", ON=" + ON + '}';
    }

    
    public boolean isOn(){
        return this.ON;
    }
    
    
}

    
    
    

