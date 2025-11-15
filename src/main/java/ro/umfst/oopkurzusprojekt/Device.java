/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.umfst.oopkurzusprojekt;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Laptop
 */
public abstract class Device {

    private int deviceId;
    private String deviceName;
    private int pricePerDay;
    private boolean isRentable;
    
    private Date dateTaken;          
    private int rentalDuration;      
    private Company currentRenter;   
    
    private Date lastReturnDate;
    private Company lastRenter;
    
    public Device(int deviceId,String deviceName,int pricePerDay,boolean isRentable,Date dateTaken,int rentalDuration,Company currentRenter,Date lastReturnDate,Company lastRenter){
        
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.pricePerDay = pricePerDay;
        this.isRentable = isRentable;
        this.dateTaken = dateTaken;
        this.rentalDuration = rentalDuration;
        this.currentRenter = currentRenter;
        this.lastReturnDate = lastReturnDate;
        this.lastRenter = lastRenter;
    }
}
