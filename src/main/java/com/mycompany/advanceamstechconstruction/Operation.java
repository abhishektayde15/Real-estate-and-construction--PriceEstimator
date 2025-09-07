/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class Operation {
    public static double getTotal(Plot plot){
        if(plot.getSectorName().equalsIgnoreCase("A")){
            return (plot.getPlotArea()*Values.sectorARate);
        }
        else if (plot.getSectorName().equalsIgnoreCase("B")){
            return (plot.getPlotArea()*Values.sectorBRate);
        }
        else if(plot.getSectorName().equalsIgnoreCase("C")){
            return (plot.getPlotArea()*Values.sectorCRate);
        }
        return -1;
        
    }
    public static double getTotalpriceAfterDiscount(double totalprice ,double discountValue){
        return ((totalprice*discountValue)/100);
    }
    public static double getSubsidyAmmount(double price){
        if(price<=Values.subsidiyAmmountCutOff){
            return price-Values.subsideyAmmount;
        }
        else{
            return price;
        }
    }
    public static double getRegistryAmmount(double subsidyCost,User user){
        if(user.getgender().equalsIgnoreCase("Male")){
            return (subsidyCost*Values.registryChargeMale)/100;
        }
        else if(user.getuserName().equalsIgnoreCase("Female")){
            return (subsidyCost*Values.registryChargeFeMale);
        }
        return -1;
    }
    public static double getgreenTax(double subsidyCost){
        return (subsidyCost*Values.greenTax)/100;
    }
    public static double getCGST(double subsidyCost){
        return (subsidyCost*Values.cgst)/100;
    }
    public static double getSGST(double subsidyCost){
        return (subsidyCost*Values.sgst);
    }
    public static double getSocityDevlopmenttax(double subsidyCost,Plot plot){
        if(plot.getSectorName().equalsIgnoreCase("A")){
            return (subsidyCost*Values.societyDevlopmentTaxA);
        }
        else if(plot.getSectorName().equalsIgnoreCase("B")){
            return subsidyCost*Values.societyDevlopmenttaxB;
        }
        else if(plot.getSectorName().equalsIgnoreCase("C")){
            return subsidyCost*Values.societyDevlopmenttaxC;
        }
        return -1;
    }
    
    public static double getTotalClubmembership(Plot plot){
        if(plot.getSectorName().equalsIgnoreCase("A")){
            return Values.clubMemberShipA;
        }   
        else if(plot.getSectorName().equalsIgnoreCase("B")){
                return Values.clubMembetshipB;
                }
        else if(plot.getSectorName().equalsIgnoreCase("C")){
            return Values.clubMemberShipC;
        }
        return -1;
    }
    
    
}
