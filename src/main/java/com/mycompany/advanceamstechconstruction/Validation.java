/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class Validation {
    
    public static boolean validateLength(double length ,String sectorName){
        if(sectorName.equalsIgnoreCase("B")){
            if(length>=Limitations.MinLengthB && length<=Limitations.MaxLengthB){
                return true;
            }
            else{
                return false;
            }
        }
        else if(sectorName.equalsIgnoreCase("C")){
            if(length>=Limitations.MinLengthC && length<=Limitations.MaxLengthC){
                return true;
            }
            else{
                return false;
            }
        }
        else {
            if(length==Limitations.LengthA){
                return true;
            }
            else{
                return false;
            }
        }
    }
    
    public static boolean validWidth(double width,String sectorName){
        if(sectorName.equalsIgnoreCase("C")){
            if(width>=Limitations.MinWidthC && width<=Limitations.MaxWidthC){
                return true;
            }
            else{
                return false;
            }
        }
        else if(sectorName.equalsIgnoreCase("B")){
            if(width==Limitations.WidthB){
                return true;
            }
            else{
                return false;
            }
            
        }
        else if(sectorName.equalsIgnoreCase("A")){
            if(width==Limitations.WidthA){
                return true;
            }
            else{
                return false;
            }
        }
        return false;
    }
}
