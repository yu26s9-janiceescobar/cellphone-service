package com.pluralsight;
/*This class stores information about a cellphone, including serial number,
*carrier, phone number and owner.*/
public class CellPhone {
    private int serialNumber;
    private String model;
    private String carrier;
    private String phoneNumber;
    private String owner;

    public CellPhone(int serialNumber, String model, String carrier, String phoneNumber, String owner) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.carrier = carrier;
        this.phoneNumber = phoneNumber;
        this.owner = owner;
    }
    public int getSerialNumber(){
        return this.serialNumber;
    }
    public void setSerialNumber(int serialNumber){
        this.serialNumber = serialNumber;
    }

    public String getModel(){
        return this.model;
    }
    public void setModel(String model){
        this.model = model;
    }

    public String getCarrier(){
        return this.carrier;
    }
    public void setCarrier(String carrier){
        this.carrier = carrier;
    }

    public String getPhoneNumber(){
        return this.phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public String getOwner(){
        return this.owner;
    }
    public void setOwner(String owner){
        this.owner = owner;
    }
    /*Overrides the built-in toString method
    to return the cellphone information in an organized format.*/
    @Override
    public String toString(){
        return "---CellPhone Information---" +
                "\nSerial Number: " + serialNumber +
                "\nModel: " + model +
                "\nCarrier: " + carrier +
                "\nPhone Number: " + phoneNumber +
                "\nOwner: " + owner;
    }
}
