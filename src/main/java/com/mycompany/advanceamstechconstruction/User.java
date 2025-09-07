/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.advanceamstechconstruction;

/**
 *
 * @author ACER
 */
public class User {
    private String userName;
    private String gender;
    public User(String name,String gender){
        this.userName=name;
        this.gender=gender;
    }
    public void setuserName(String name){
        this.userName=name;
    }
    public String getuserName(){
        return userName;
    }
    public void setgender(){
        this.gender=gender;
    }
    public String getgender(){
        return gender;
    }
    
}
