/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class Plot {
    private double Length;
    private double Width;
    private String sectorName;
    
    public Plot(){
        this.Length=50;
        this.Width=20;
        sectorName="A";
        
    }
    public Plot(double Length){
        this.Length=Length;
        this.Width=50;
        sectorName="B";
        
    }
    public Plot (double Length,double Width){
        this.Length=Length;
        this.Width=Width;
        sectorName="C";
    }
    
    public double getLength() {
        return Length;
    }

    public void setLength(double length) {
        this.Length = length;
    }

    public double getWidth() {
        return Width;
    }

    public void setWidth(double width) {
        this.Width = width;
    }

    public String getSectorName() {
        return sectorName;
    }

     public double getPlotArea() {
        return Length * Width;
    }

    
    
}
