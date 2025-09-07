/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class AdvanceAmstechConstruction {

    public static void main(String[] args) {
      String userName="Abhishek";
      String gender="Male";
      double length=80;
      double width=50;
      String sectorName="B";
      
      boolean validateLength=Validation.validateLength(length, sectorName);
      if(validateLength ==true){
          Plot plot=new Plot(length);
          User user=new User(userName,gender);
          Estimation.Print(plot, user);   
      }
      
    }
}
