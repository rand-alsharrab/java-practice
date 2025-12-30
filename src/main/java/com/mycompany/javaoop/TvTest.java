/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

public class TvTest {
    public static void FillArray(Tv[] arr) {
        for(int i =0 ; i<arr.length ; i++){
            arr[i]=new Tv();
            arr[i].TurnOn();
            arr[i].SetAll(i + 1,3);
        }
        
    }
    public static void PrintONTvs(Tv[] arr){
        for(int i =0 ; i< arr.length ;i++ ){
         if (arr[i].isOn()){
             System.out.println(arr[i]);;
             
         }
        }
    }
}
