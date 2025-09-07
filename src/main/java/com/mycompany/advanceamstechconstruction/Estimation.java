/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class Estimation {
    public static void Print(Plot plot,User user){
        System.out.println("Name :"+user.getuserName());
        System.out.println("Gender :"+user.getgender());
        System.out.println("Plot Length :"+plot.getLength());
        System.out.println("Plot Width :"+plot.getWidth());
        System.out.println("SectorName :"+plot.getSectorName());
        double area=plot.getPlotArea();
        
        double totalcost=Operation.getTotal(plot);
        double discountRate = 2;
        double discountValue=Operation.getTotalpriceAfterDiscount(totalcost, discountRate);
        double totalCostAfterDiscount=totalcost-discountValue;
        double subsidyCost=Operation.getSubsidyAmmount(totalCostAfterDiscount);
        double totalRegistry=Operation.getRegistryAmmount(subsidyCost, user);
        double greenTax=Operation.getSocityDevlopmenttax(subsidyCost, plot);
        double SocietyDevlopmentTax=Operation.getSocityDevlopmenttax(subsidyCost, plot);
        double cgst=Operation.getCGST(subsidyCost);
        double sgst=Operation.getSGST(subsidyCost);
        double clubMemerShip=Operation.getTotalClubmembership(plot);
       double gerandTotal=subsidyCost+totalRegistry+greenTax+SocietyDevlopmentTax+cgst+sgst+clubMemerShip;
        System.out.println("plot Area :"+plot.getPlotArea());
        System.out.println("Total Cost :"+totalcost);
        System.out.println("Discount Rate :"+discountRate);
        System.out.println("Discount Cost :"+discountValue);
        System.out.println("price After Discount :"+totalCostAfterDiscount);
        System.out.println("Plot subsidy Cost :"+subsidyCost);
        System.out.println("Socirty Devlopment Tax :"+SocietyDevlopmentTax);
        System.out.println("Registry Cost :"+totalRegistry);
        System.out.println("Green Tax :"+greenTax);
        System.out.println("cgst :"+cgst);
        System.out.println("sgst :"+sgst);
        System.out.println("clubMemerShip :"+clubMemerShip);
        System.out.println("=================================================");
        System.out.println("Grand Total :"+gerandTotal);
        
        
        
        
        
    }
            
}
